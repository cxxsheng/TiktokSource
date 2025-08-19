package com.ss.android.ugc.playerkit.feedback;

import X.C1489905le;
import X.C20059413Tx;
import X.C659570PnE;
import X.InterfaceC1490205lh;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class VideoItemAdapter extends RecyclerView.Adapter<VideoItemViewHolder> {
    public final List<C659570PnE> a = new ArrayList();
    public final int b;
    public final int c;
    public InterfaceC1490205lh d;

    public static final class VideoItemViewHolder extends RecyclerView.ViewHolder {
        public final RelativeLayout a;
        public final Lazy b;
        public final Lazy c;
        public C659570PnE d;

        public final ImageView h2() {
            Object value = this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (ImageView) value;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VideoItemViewHolder(RelativeLayout view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.a = view;
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 502));
            this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 503));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public VideoItemAdapter(Context context) {
        int dimension;
        Resources resources;
        if (context != null && (resources = context.getResources()) != null) {
            dimension = (int) resources.getDimension(R.dimen.__res_0x7f070002);
        } else {
            dimension = 0;
        }
        this.b = dimension;
        if (context != null) {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            this.c = ((point.x / 3) * 165) / 124;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3518, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
        return new VideoItemViewHolder((RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        VideoItemViewHolder holder = (VideoItemViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i % 3 == 2) {
            holder.a.setPadding(0, 0, 0, this.b);
        } else {
            RelativeLayout relativeLayout = holder.a;
            int i2 = this.b;
            relativeLayout.setPadding(0, 0, i2, i2);
        }
        holder.a.getLayoutParams().height = this.c;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS16S0200000_2(holder, this, 1212));
        holder.h2().setActivated(C1489905le.e.contains(((C659570PnE) ((ArrayList) this.a).get(i)).LIZ));
        C659570PnE history = (C659570PnE) ((ArrayList) this.a).get(i);
        Intrinsics.checkNotNullParameter(history, "history");
        holder.d = history;
        IFeedbackController iFeedbackControllerLJ = C20059413Tx.LJ();
        if (iFeedbackControllerLJ != null) {
            String str = history.LIZIZ;
            Object value = holder.b.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            iFeedbackControllerLJ.loadImageInto(str, (ImageView) value);
        }
    }
}
