package com.ss.android.ugc.aweme.im.sdk.systemshare;

import X.AbstractC1843000xx1;
import X.InterfaceC1843430xxi;
import X.InterfaceC1843450xxk;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SystemSearchShareMemberListViewHolder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1021S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SystemSearchShareListAdapter extends SearchShareListAdapter {
    public final SystemSearchShareFragment P;
    public InterfaceC1843430xxi Q;
    public InterfaceC1843450xxk R;
    public final Map<String, String> S;
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> T;

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter
    public final Function3<Integer, Integer, View, Unit> LLLZLZ() {
        return this.T;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemSearchShareListAdapter(SystemSearchShareFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.P = fragment;
        this.S = new LinkedHashMap();
        this.T = new ALambdaS1021S0100000_36(this, 14);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter, X.AbstractC1842950xww
    public final AbstractC1843000xx1 LLLZIIL(ViewGroup parent, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new SystemSearchShareMemberListViewHolder(owner, parent);
    }
}
