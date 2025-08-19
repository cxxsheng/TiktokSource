package com.ss.android.ugc.aweme.im.sdk.detail.adapter;

import X.C058K;
import X.C0FEA;
import X.C1708440uRz;
import X.C1708460uS1;
import X.C555440Ljf;
import Y.ACListenerS7S0101000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.sdk.widget.EllipsizeLayout;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class BadMemberListAdapterOld extends RecyclerView.Adapter<C1708460uS1> {
    public C058K a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(637));

    public final List<C1708440uRz> LLLLIL() {
        return (List) this.b.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return LLLLIL().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C1708460uS1.j;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1904, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1708460uS1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        UrlModel urlModel;
        List<String> urlList;
        C1708460uS1 holder = (C1708460uS1) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1708440uRz c1708440uRz = LLLLIL().get(i);
        holder.getClass();
        if (c1708440uRz != null) {
            UrlModel urlModel2 = c1708440uRz.LIZJ;
            if (urlModel2 == null || urlModel2.getUrlList() == null || ((urlModel = c1708440uRz.LIZJ) != null && (urlList = urlModel.getUrlList()) != null && urlList.size() == 0)) {
                C555440Ljf c555440Ljf = new C555440Ljf(holder.a);
                c555440Ljf.LIZ("cause_BadMemberListViewHolderOld");
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LJ = R.drawable.im_ic_img_signin_defaultavatar;
                ImFrescoHelper.loadFresco(frescoLoadParams);
            } else {
                ImFrescoHelper.LIZ(holder.a, c1708440uRz.LIZJ, "BadMemberListViewHolderOld1");
            }
            DmtTextView dmtTextView = holder.b;
            if (dmtTextView != null) {
                String str = c1708440uRz.LIZIZ;
                if (str == null) {
                    str = "";
                }
                dmtTextView.setText(str);
            }
            Integer num = c1708440uRz.LIZLLL;
            if (num != null && num.intValue() == 2) {
                DmtTextView dmtTextView2 = holder.c;
                if (dmtTextView2 != null) {
                    dmtTextView2.setVisibility(0);
                }
                DmtTextView dmtTextView3 = holder.c;
                if (dmtTextView3 != null) {
                    dmtTextView3.setText(C0FEA.LIZ(R.string.__res_0x7f11333a));
                }
            } else {
                DmtTextView dmtTextView4 = holder.c;
                if (dmtTextView4 != null) {
                    dmtTextView4.setVisibility(8);
                }
            }
            if (c1708440uRz.LJ != null) {
                EllipsizeLayout ellipsizeLayout = holder.d;
                if (ellipsizeLayout != null) {
                    ellipsizeLayout.setVisibility(0);
                }
                DmtTextView dmtTextView5 = holder.e;
                if (dmtTextView5 != null) {
                    dmtTextView5.setText(c1708440uRz.LJ);
                }
                Long l = c1708440uRz.LJFF;
                if (l != null) {
                    long jLongValue = l.longValue();
                    DmtTextView dmtTextView6 = holder.f;
                    if (dmtTextView6 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(" · ");
                        sb.append(TimeUtils.formatCreateTimeDesc(holder.itemView.getContext(), jLongValue));
                        dmtTextView6.setText(StringBuilderCache.release(sb));
                    }
                }
            } else {
                EllipsizeLayout ellipsizeLayout2 = holder.d;
                if (ellipsizeLayout2 != null) {
                    ellipsizeLayout2.setVisibility(8);
                }
            }
            LinearLayout linearLayout = holder.g;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            Integer num2 = c1708440uRz.LJI;
            if (num2 != null && num2.intValue() == 1) {
                DmtTextView dmtTextView7 = holder.h;
                if (dmtTextView7 != null) {
                    dmtTextView7.setText(C0FEA.LIZ(R.string.__res_0x7f114073));
                }
            } else {
                Integer num3 = c1708440uRz.LJI;
                if (num3 != null && num3.intValue() == 2) {
                    DmtTextView dmtTextView8 = holder.h;
                    if (dmtTextView8 != null) {
                        dmtTextView8.setText(C0FEA.LIZ(R.string.__res_0x7f11409d));
                    }
                } else {
                    Integer num4 = c1708440uRz.LJI;
                    if (num4 != null && num4.intValue() == 3) {
                        DmtTextView dmtTextView9 = holder.h;
                        if (dmtTextView9 != null) {
                            dmtTextView9.setText(C0FEA.LIZ(R.string.__res_0x7f114074));
                        }
                    } else {
                        LinearLayout linearLayout2 = holder.g;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(8);
                        }
                    }
                }
            }
            ImageView imageView = holder.i;
            if (imageView != null) {
                imageView.setSelected(c1708440uRz.LJII);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS7S0101000_2(i, this, 76));
    }
}
