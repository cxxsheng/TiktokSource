package com.bytedance.ies.ezlist.adapter.footer;

import X.C850020XGb;
import X.C850070XGg;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class EzFooterViewHolder extends EzViewHolder<C850070XGg> {
    public final int a;
    public final boolean b;

    public void h2() {
    }

    public void i2() {
    }

    public void j2(boolean z) {
    }

    public void k2() {
    }

    public EzFooterViewHolder(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, this.a, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(C850070XGg c850070XGg, int i, List list) {
        C850070XGg item = c850070XGg;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        int i2 = C850020XGb.LIZ[item.LIZ.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            j2(false);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        j2(true);
                    }
                } else {
                    h2();
                }
            } else {
                i2();
            }
        } else {
            k2();
        }
        if (this.b && item.LIZ == FooterState.LOAD_STATE_HAS_MORE) {
            EzListAdapter.LLLLLIL(getAdapter());
        }
    }
}
