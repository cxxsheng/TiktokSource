package com.ss.android.ugc.aweme.davinci.views;

import X.C1F84;
import X.C677640QbH;
import X.C697830RIs;
import X.C783770Ui4;
import X.C792980Uwv;
import X.C792990Uww;
import X.C793180UxF;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
public final class ImmutableFrameAdapterV2 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C1F84 a;
    public final List<C783770Ui4> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public ImmutableFrameAdapterV2(C1F84 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.a = provider;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d01eb, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C792980Uwv(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        C792980Uwv c792980Uwv;
        RoundImageView roundImageView;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        C1F84 c1f84 = this.a;
        String path = ((C783770Ui4) ((ArrayList) this.b).get(i)).LIZ;
        long j = ((C783770Ui4) ((ArrayList) this.b).get(i)).LIZIZ;
        long j2 = 1000;
        c1f84.getClass();
        Intrinsics.checkNotNullParameter(path, "path");
        Bitmap bitmap = c1f84.LIZIZ.get(new C792990Uww(path, j / j2, "range"));
        if (bitmap == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("data[position].width =");
            sb.append(((C783770Ui4) ((ArrayList) this.b).get(i)).LIZLLL);
            StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("data[position].height =");
            sb2.append(((C783770Ui4) ((ArrayList) this.b).get(i)).LJ);
            StringBuilderCache.release(sb2);
            Pair<Integer, Integer> pairLIZJ = C677640QbH.LIZJ(C793180UxF.LIZJ / 2, C793180UxF.LIZLLL / 2, C697830RIs.LIZJ, C697830RIs.LIZLLL);
            if (pairLIZJ != null) {
                try {
                    this.a.LIZIZ(((C783770Ui4) ((ArrayList) this.b).get(i)).LIZ, ((C783770Ui4) ((ArrayList) this.b).get(i)).LIZIZ / j2, pairLIZJ.getFirst().intValue(), 0, ((C783770Ui4) ((ArrayList) this.b).get(i)).LJFF, new ALambdaS999S0100000_12(this, 5));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dav.vie3.imm12", "obivhol", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("由于默认拒绝策略，线程crash");
                    sb3.append(e);
                    StringBuilderCache.release(sb3);
                }
            }
        }
        if (((C783770Ui4) ((ArrayList) this.b).get(i)).LIZJ == 1.0f) {
            i2 = C793180UxF.LIZJ;
        } else {
            i2 = (int) (C793180UxF.LIZJ * ((C783770Ui4) ((ArrayList) this.b).get(i)).LIZJ);
        }
        if ((viewHolder instanceof C792980Uwv) && (c792980Uwv = (C792980Uwv) viewHolder) != null && (roundImageView = c792980Uwv.a) != null) {
            C677640QbH.LIZLLL(roundImageView, i2);
            if (bitmap != null) {
                roundImageView.setImageBitmap(bitmap);
            }
            if (i == 0) {
                int i3 = C793180UxF.LIZIZ;
                roundImageView.LIZJ(i3, i3, 0, 0);
            } else if (i == getItemCount() - 1) {
                int i4 = C793180UxF.LIZIZ;
                roundImageView.LIZJ(0, 0, i4, i4);
            } else {
                roundImageView.LIZJ(0, 0, 0, 0);
            }
        }
    }
}
