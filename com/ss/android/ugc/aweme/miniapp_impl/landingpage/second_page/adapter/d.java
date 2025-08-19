package com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter;

import X.C20229713yu;
import X.C20230613z3;
import X.C20230713z4;
import X.C564290Lxw;
import X.InterfaceC20230013yx;
import X.InterfaceC20230113yy;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.activity.SearchPageActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class d extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<String> a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void registerAdapterDataObserver(RecyclerView.AdapterDataObserver adapterDataObserver) {
        super.registerAdapterDataObserver(adapterDataObserver);
    }

    public class a extends RecyclerView.ViewHolder {
        public DmtTextView a;

        public a(View view) {
            super(view);
            this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._28x_res_0x7f0abd8d);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e83, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final String str = (String) ((ArrayList) this.a).get(i);
        if (viewHolder instanceof a) {
            a aVar = (a) viewHolder;
            aVar.a.setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(aVar.a, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    String str2 = str;
                    C20229713yu c20229713yu = C20229713yu.LJI;
                    InterfaceC20230113yy interfaceC20230113yy = c20229713yu.LJ;
                    if (interfaceC20230113yy != null) {
                        SearchPageActivity searchPageActivity = ((C20230713z4) interfaceC20230113yy).LIZ;
                        searchPageActivity.Y3();
                        searchPageActivity.c.setText(str2);
                        searchPageActivity.c.setSelection(str2.length());
                        searchPageActivity.Z3();
                        c20229713yu.LIZ(str2);
                        c20229713yu.LIZIZ(str2);
                        InterfaceC20230013yx interfaceC20230013yx = c20229713yu.LJFF;
                        if (interfaceC20230013yx != null) {
                            ((C20230613z3) interfaceC20230013yx).LIZ.uV();
                        }
                    }
                }
            });
            DmtTextView dmtTextView = aVar.a;
            if (!Intrinsics.areEqual((Object) null, Boolean.FALSE) && dmtTextView != null) {
                ViewCompat.setAccessibilityDelegate(dmtTextView, new C564290Lxw(null, Button.class.getName()));
            }
        }
    }
}
