package com.ss.android.ugc.aweme.davinci.views;

import X.C1F84;
import X.C677640QbH;
import X.C697830RIs;
import X.C782470Ufy;
import X.C783760Ui3;
import X.C792990Uww;
import X.C793190UxG;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS999S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ImmutableFrameAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C1F84 a;
    public final List<C783760Ui3> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public ImmutableFrameAdapter(C1F84 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.a = provider;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d01ea, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C782470Ufy(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        C782470Ufy c782470Ufy;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        C1F84 c1f84 = this.a;
        String path = ((C783760Ui3) ((ArrayList) this.b).get(i)).LIZ;
        long j = ((C783760Ui3) ((ArrayList) this.b).get(i)).LIZIZ;
        long j2 = 1000;
        c1f84.getClass();
        Intrinsics.checkNotNullParameter(path, "path");
        Bitmap bitmap = c1f84.LIZIZ.get(new C792990Uww(path, j / j2, "range"));
        if (bitmap == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("data[position].width =");
            sb.append(((C783760Ui3) ((ArrayList) this.b).get(i)).LIZLLL);
            StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("data[position].height =");
            sb2.append(((C783760Ui3) ((ArrayList) this.b).get(i)).LJ);
            StringBuilderCache.release(sb2);
            Pair<Integer, Integer> pairLIZJ = C677640QbH.LIZJ(C793190UxG.LIZIZ / 2, C793190UxG.LIZJ / 2, C697830RIs.LIZJ, C697830RIs.LIZLLL);
            if (pairLIZJ != null) {
                try {
                    this.a.LIZIZ(((C783760Ui3) ((ArrayList) this.b).get(i)).LIZ, ((C783760Ui3) ((ArrayList) this.b).get(i)).LIZIZ / j2, pairLIZJ.getFirst().intValue(), pairLIZJ.getSecond().intValue(), ((C783760Ui3) ((ArrayList) this.b).get(i)).LJFF, new ALambdaS999S0100000_12(this, 4));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dav.vie3.imm13", "obivhol", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("由于默认拒绝策略，线程crash");
                    sb3.append(e);
                    StringBuilderCache.release(sb3);
                }
            }
        }
        if (((C783760Ui3) ((ArrayList) this.b).get(i)).LIZJ == 1.0f) {
            i2 = C793190UxG.LIZIZ;
        } else {
            i2 = (int) (C793190UxG.LIZIZ * ((C783760Ui3) ((ArrayList) this.b).get(i)).LIZJ);
        }
        if ((viewHolder instanceof C782470Ufy) && (c782470Ufy = (C782470Ufy) viewHolder) != null && (imageView = c782470Ufy.a) != null) {
            C677640QbH.LIZLLL(imageView, i2);
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
            }
        }
    }
}
