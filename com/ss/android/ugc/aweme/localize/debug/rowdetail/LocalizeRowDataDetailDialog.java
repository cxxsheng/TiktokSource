package com.ss.android.ugc.aweme.localize.debug.rowdetail;

import X.C298200Bfj;
import X.C298220Bfl;
import X.C298240Bfn;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LocalizeRowDataDetailDialog extends DialogFragment {
    public final C298200Bfj adapter;
    public List<C298240Bfn> presetData;

    public final C298200Bfj getAdapter() {
        return this.adapter;
    }

    public final List<C298240Bfn> getPresetData() {
        return this.presetData;
    }

    public LocalizeRowDataDetailDialog() {
        super(R.layout.__res_0x7f0d22c0);
        this.presetData = CollectionsKt__CollectionsKt.emptyList();
        this.adapter = new C298200Bfj();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = (int) (getResources().getDisplayMetrics().widthPixels * 0.9d);
            window.setAttributes(attributes);
        }
    }

    private final String toLogString(C298220Bfl c298220Bfl) {
        StringBuilderCache.get();
        throw null;
    }

    public final void setPresetData(List<C298240Bfn> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.presetData = list;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            recyclerView.addItemDecoration(new DividerItemDecoration(requireContext(), 1));
            recyclerView.setAdapter(this.adapter);
        }
        C298200Bfj c298200Bfj = this.adapter;
        List<C298240Bfn> dataList = this.presetData;
        c298200Bfj.getClass();
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        ((ArrayList) c298200Bfj.a).clear();
        ((ArrayList) c298200Bfj.a).addAll(dataList);
        c298200Bfj.notifyDataSetChanged();
    }
}
