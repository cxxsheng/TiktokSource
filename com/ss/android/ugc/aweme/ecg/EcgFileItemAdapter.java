package com.ss.android.ugc.aweme.ecg;

import X.C286420B4j;
import X.C288210BBg;
import X.C652702Zu;
import X.InterfaceC288220BBh;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class EcgFileItemAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public InterfaceC288220BBh a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS837S0100000_6(this, 292));
    public final List<C652702Zu> c = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return super.getItemViewType(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ef9, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C286420B4j(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (C288210BBg) this.b.getValue());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C286420B4j c286420B4j = (C286420B4j) holder;
        C652702Zu get = (C652702Zu) ((ArrayList) this.c).get(i);
        c286420B4j.getClass();
        Intrinsics.checkNotNullParameter(get, "get");
        c286420B4j.d = get;
        TextView textView = c286420B4j.b;
        if (textView != null) {
            Date date = new Date(get.LIZJ);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getDefault());
            textView.setText(simpleDateFormat.format(date));
        }
        if (get.LIZIZ) {
            ImageView imageView = c286420B4j.c;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f082642);
                return;
            }
            return;
        }
        ImageView imageView2 = c286420B4j.c;
        if (imageView2 == null) {
            return;
        }
        imageView2.setImageResource(R.drawable.__res_0x7f082643);
    }
}
