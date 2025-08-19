package com.ss.android.ugc.aweme.closefriends.moment.adapter;

import X.C059V;
import X.C1400850mRs;
import X.C1401210mSS;
import X.C1402430mUQ;
import X.C700880RUl;
import Y.AConsumerS116S0100000_29;
import Y.AFunctionS462S0100000_29;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final Fragment b;
    public C059V c;
    public List<? extends C1402430mUQ> d;
    public int e;
    public int f;
    public String g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        List<? extends C1402430mUQ> list = this.d;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        return size + this.f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int size;
        List<? extends C1402430mUQ> list = this.d;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (i < size) {
            return 0;
        }
        return 1;
    }

    public final void setData(List<? extends C1402430mUQ> list) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setData: ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        List<? extends C1402430mUQ> list2 = this.d;
        if (list2 != null && !list2.isEmpty()) {
            List<? extends C1402430mUQ> list3 = this.d;
            ArrayList arrayList = new ArrayList();
            if (list == null) {
                list = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(list);
            Observable.just("").map(new AFunctionS462S0100000_29((Function1) new ALambdaS502S0200000_29((List) arrayList, (List<C700880RUl>) list3, (List<C700880RUl>) 11), 2)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS502S0200000_29(this, (MomentListAdapter) arrayList, (List<C1402430mUQ>) 12), 34), new AConsumerS116S0100000_29((Function1) AFLambdaS375S0000000_18.get$arr$(14), 34));
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        arrayList2.addAll(list);
        this.d = arrayList2;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i != 1) {
            if (i != 2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d1002, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C1401210mSS(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d1003, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0mST
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                }
            };
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d1004, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3) { // from class: X.08mP
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "itemView");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.ria);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3.getContext());
                builderCreateDefaultBuilder.setEmptyViewStatus(new DmtDefaultStatus.Builder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3.getContext()).build());
                ((DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setBuilder(builderCreateDefaultBuilder);
            }
        };
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0126  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r19, final int r20) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.moment.adapter.MomentListAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public MomentListAdapter(Context context, MomentListFragment momentListFragment, String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.a = context;
        this.b = momentListFragment;
        this.e = -1;
        this.g = "";
    }

    public static void LLLLIL(long j, Uri uri, boolean z, Throwable th, int i) {
        String str;
        String message;
        long j2 = 1000000;
        long jNanoTime = (System.nanoTime() - j) / j2;
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("url", String.valueOf(uri));
        pairArr[1] = TuplesKt.to("duration", String.valueOf(jNanoTime));
        if (th == null) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("status", str);
        pairArr[3] = TuplesKt.to("is_cached", String.valueOf(z));
        pairArr[4] = TuplesKt.to(Scene.SCENE_SERVICE, "MomentList");
        if (th == null || (message = th.getMessage()) == null) {
            message = "";
        }
        pairArr[5] = TuplesKt.to("error", message);
        pairArr[6] = TuplesKt.to("params_moment_index", String.valueOf(i));
        pairArr[7] = TuplesKt.to("start_time", String.valueOf(j / j2));
        C1400850mRs.LIZ("close_friends_image_load", MapsKt__MapsKt.mapOf(pairArr));
    }
}
