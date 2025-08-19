package com.ss.android.ugc.aweme.miniapp_impl.address;

import X.InterfaceC2227401Bzr;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_api.model.CityModel;
import java.util.List;

/* loaded from: classes43.dex */
public final class a implements InterfaceC2227401Bzr {
    public int LIZ = -1;
    public int LIZIZ = -1;
    public int LIZJ = -1;
    public final Context LIZLLL;
    public View LJ;
    public TextView LJFF;
    public TextView LJI;
    public TextView LJII;
    public RecyclerView LJIIIIZZ;
    public DmtLoadingLayout LJIIIZ;
    public b LJIIJ;
    public e LJIIJJI;
    public d LJIIL;
    public List<CityModel> LJIILIIL;

    public interface d {
    }

    /* loaded from: classes45.dex */
    public interface e {
        void dialogClose();
    }

    public class b extends RecyclerView.Adapter<c> {
        public final Context c;
        public List<CityModel> d;
        public InterfaceC2227401Bzr e;
        public int b = -1;
        public int a = 0;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            List<CityModel> list = this.d;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new c(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.c), R.layout.__res_0x7f0d1dc0, viewGroup, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            c cVar = (c) viewHolder;
            UIUtils.setText(cVar.a, this.d.get(i).getName());
            cVar.a.setText(this.d.get(i).getName());
            if (this.b == i) {
                cVar.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.c.getResources(), R.color.__res_0x7f060156));
            } else {
                cVar.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.c.getResources(), R.color.TextReverse3));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cVar.a, new com.ss.android.ugc.aweme.miniapp_impl.address.b(this, i));
        }

        public b(a aVar, Context context, List list) {
            this.d = list;
            this.c = context;
        }
    }

    public class c extends RecyclerView.ViewHolder {
        public final TextView a;

        public c(View view) {
            super(view);
            this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dmi);
        }
    }

    public final void LIZ(int i) {
        int i2 = R.color.TextReverse;
        int i3 = 0;
        if (i != -1 && i != 0) {
            if (i != 1) {
                if (i == 2) {
                    UIUtils.setViewVisibility(this.LJI, 0);
                    TextView textView = this.LJII;
                    if (this.LIZJ == -1) {
                        i3 = 8;
                    }
                    UIUtils.setViewVisibility(textView, i3);
                    if (UIUtils.isViewVisible(this.LJII)) {
                        this.LJII.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZLLL.getResources(), R.color.__res_0x7f060156));
                        this.LJI.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZLLL.getResources(), R.color.TextReverse));
                    } else {
                        this.LJI.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZLLL.getResources(), R.color.__res_0x7f060156));
                        this.LJFF.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZLLL.getResources(), R.color.TextReverse));
                    }
                    CityModel cityModel = this.LJIILIIL.get(this.LIZ).getChildren().get(this.LIZIZ);
                    b bVar = this.LJIIJ;
                    List<CityModel> children = cityModel.getChildren();
                    int i4 = this.LIZJ;
                    bVar.a = 2;
                    bVar.d = children;
                    bVar.b = i4;
                    bVar.notifyDataSetChanged();
                    if (this.LIZIZ != -1) {
                        UIUtils.setText(this.LJI, cityModel.getName());
                    }
                    if (this.LIZJ != -1 && !CollectionUtils.isEmpty(cityModel.getChildren())) {
                        UIUtils.setText(this.LJII, cityModel.getChildren().get(this.LIZJ).getName());
                    }
                    int i5 = this.LIZJ;
                    if (i5 != -1) {
                        this.LJIIIIZZ.scrollToPosition(i5);
                    }
                }
            } else {
                TextView textView2 = this.LJI;
                if (this.LIZIZ == -1) {
                    i3 = 8;
                }
                UIUtils.setViewVisibility(textView2, i3);
                UIUtils.setViewVisibility(this.LJII, 8);
                if (UIUtils.isViewVisible(this.LJI)) {
                    this.LJI.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZLLL.getResources(), R.color.__res_0x7f060156));
                    this.LJFF.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZLLL.getResources(), R.color.TextReverse));
                } else {
                    this.LJFF.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZLLL.getResources(), R.color.__res_0x7f060156));
                }
                b bVar2 = this.LJIIJ;
                List<CityModel> children2 = this.LJIILIIL.get(this.LIZ).getChildren();
                int i6 = this.LIZIZ;
                bVar2.a = 1;
                bVar2.d = children2;
                bVar2.b = i6;
                bVar2.notifyDataSetChanged();
                int i7 = this.LIZIZ;
                if (i7 != -1) {
                    this.LJIIIIZZ.scrollToPosition(i7);
                }
            }
        } else {
            UIUtils.setViewVisibility(this.LJI, 8);
            UIUtils.setViewVisibility(this.LJII, 8);
            TextView textView3 = this.LJFF;
            Resources resources = this.LIZLLL.getResources();
            if (this.LIZ != -1) {
                i2 = R.color.__res_0x7f060156;
            }
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2));
            b bVar3 = this.LJIIJ;
            List<CityModel> list = this.LJIILIIL;
            int i8 = this.LIZ;
            bVar3.a = 0;
            bVar3.d = list;
            bVar3.b = i8;
            bVar3.notifyDataSetChanged();
            int i9 = this.LIZ;
            if (i9 != -1) {
                this.LJIIIIZZ.scrollToPosition(i9);
            }
        }
        if (this.LIZ != -1 && UIUtils.isViewVisible(this.LJFF)) {
            UIUtils.setText(this.LJFF, this.LJIILIIL.get(this.LIZ).getName());
        }
    }

    public a(Context context, List<CityModel> list) {
        ACListenerS42S0100000_4 aCListenerS42S0100000_4 = new ACListenerS42S0100000_4(this, 422);
        this.LIZLLL = context;
        this.LJIILIIL = list;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d01df, (ViewGroup) null);
        this.LJ = viewInflate;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dme);
        this.LJIIIIZZ = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        b bVar = new b(this, context, this.LJIILIIL);
        this.LJIIJ = bVar;
        bVar.e = this;
        this.LJIIIIZZ.setAdapter(bVar);
        this.LJFF = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJ, R.id._0al_res_0x7f0aab7b);
        this.LJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJ, R.id._0aj_res_0x7f0aab79);
        this.LJII = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJ, R.id._0ak_res_0x7f0aab7a);
        this.LJIIIZ = (DmtLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJ, R.id.mub);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJFF, aCListenerS42S0100000_4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJI, aCListenerS42S0100000_4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJII, aCListenerS42S0100000_4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJ, R.id._1x6_res_0x7f0ab58d), aCListenerS42S0100000_4);
        LIZ(-1);
    }
}
