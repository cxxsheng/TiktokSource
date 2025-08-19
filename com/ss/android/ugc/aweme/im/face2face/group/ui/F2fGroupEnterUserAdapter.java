package com.ss.android.ugc.aweme.im.face2face.group.ui;

import X.C04ZP;
import X.C1376660lor;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import com.ss.android.ugc.aweme.im.face2face.group.api.Face2FaceUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class F2fGroupEnterUserAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final /* synthetic */ int e = 0;
    public final EnterF2fParams a;
    public final List<Face2FaceUser> b;
    public Context c;
    public final Lazy d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public F2fGroupEnterUserAdapter(EnterF2fParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.b = new ArrayList();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 409));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        String uid;
        User user;
        Face2FaceUser face2FaceUser = (Face2FaceUser) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
        if (face2FaceUser != null && (user = face2FaceUser.getUser()) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        return Intrinsics.areEqual(uid, "empty_holder") ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        RoundCornerFrameLayout roundCornerFrameLayout;
        F2fNearbyUserItemView f2fNearbyUserItemView;
        int iIntValue;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Face2FaceUser face2FaceUser = (Face2FaceUser) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
        if (face2FaceUser == null) {
            return;
        }
        View view = holder.itemView;
        if ((view instanceof F2fNearbyUserItemView) && (f2fNearbyUserItemView = (F2fNearbyUserItemView) view) != null) {
            C04ZP c04zp = (C04ZP) this.d.getValue();
            if (c04zp != null && (mutableLiveData = c04zp.a) != null && (value = mutableLiveData.getValue()) != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            f2fNearbyUserItemView.LIZJ(face2FaceUser, iIntValue);
        }
        View view2 = holder.itemView;
        if ((view2 instanceof RoundCornerFrameLayout) && (roundCornerFrameLayout = (RoundCornerFrameLayout) view2) != null) {
            int itemCount = getItemCount();
            float f = C1376660lor.LIZ;
            if (itemCount > 0) {
                if (itemCount == 1) {
                    if (i == 0) {
                        roundCornerFrameLayout.setRadius(C1376660lor.LIZLLL);
                        return;
                    }
                } else if (i == 0) {
                    roundCornerFrameLayout.setRadius(C1376660lor.LIZIZ);
                    return;
                } else if (i == itemCount - 1) {
                    roundCornerFrameLayout.setRadius(C1376660lor.LIZJ);
                    return;
                }
                roundCornerFrameLayout.setRadius(C1376660lor.LJ);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        if (i == 0) {
            Intrinsics.checkNotNull(context);
            final F2fNearbyUserItemView f2fNearbyUserItemView = new F2fNearbyUserItemView(context, this.a);
            f2fNearbyUserItemView.setInEnterGroup(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(f2fNearbyUserItemView, new ViewGroup.LayoutParams(-1, -2));
            return new RecyclerView.ViewHolder(f2fNearbyUserItemView) { // from class: X.0lot
            };
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1319, parent, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.container);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.avatar_iv);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d_0_res_0x7f0a2066);
        if (this.a.isUiForHLG()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f0820fa);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.__res_0x7f0820c6);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundResource(R.drawable.__res_0x7f0820ca);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f0820f9);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.__res_0x7f0820c5);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundResource(R.drawable.__res_0x7f0820c9);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(-1, -2));
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0lou
        };
    }
}
