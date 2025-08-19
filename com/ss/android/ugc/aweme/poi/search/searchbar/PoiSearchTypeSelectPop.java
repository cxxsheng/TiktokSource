package com.ss.android.ugc.aweme.poi.search.searchbar;

import X.C0OES;
import X.C0OEU;
import X.C0OEV;
import X.C1254800ieJ;
import X.C1261570ipE;
import X.C851540XLx;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.EnableEditCreationNewCustomTag;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PoiSearchTypeSelectPop extends PopupWindow {
    public final Context LIZ;
    public final RecyclerView LIZIZ;
    public final C0OEU LIZJ;
    public final View LIZLLL;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(this);
        }
        super.dismiss();
        View view = this.LIZLLL;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBackground");
            view = null;
        }
        view.setVisibility(8);
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view) {
        int iDip2Px = (int) UIUtils.dip2Px(this.LIZ, 4.0f);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view, iDip2Px);
        } else {
            ModalEventMonitor.record(2, PoiSearchTypeSelectPop.class.getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZIZ(this, view);
            }
            LIZ(this, view, iDip2Px);
        }
        View view2 = this.LIZLLL;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBackground");
            view2 = null;
        }
        view2.setVisibility(0);
    }

    public static void LIZ(PopupWindow popupWindow, View view, int i) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        super.showAsDropDown(view, 0, i);
        C1254800ieJ.LIZ(popupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0OEU, androidx.recyclerview.widget.RecyclerView$Adapter] */
    public PoiSearchTypeSelectPop(Context context, final List<C0OES> data, final boolean z, Function2<? super Integer, ? super String, Unit> selectType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(selectType, "selectType");
        this.LIZ = context;
        View view = null;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d29d7, (ViewGroup) null);
        if (viewInflate != null) {
            this.LIZIZ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rou);
            this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.apg);
        }
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-2);
        setFocusable(true);
        setOutsideTouchable(true);
        final ALambdaS237S0300000_14 aLambdaS237S0300000_14 = new ALambdaS237S0300000_14((List) data, (List<C0OES>) this, (PoiSearchTypeSelectPop) selectType, (Function2<? super Integer, ? super String, Unit>) 53);
        ?? r4 = new RecyclerView.Adapter<C0OEV>(data, aLambdaS237S0300000_14, z) { // from class: X.0OEU
            public final List<C0OES> a;
            public final boolean b;
            public final Function1<Integer, Unit> c;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                int i2;
                C0OEV holder = (C0OEV) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C0OES struct = this.a.get(i);
                holder.getClass();
                Intrinsics.checkNotNullParameter(struct, "struct");
                holder.c.setText(struct.LIZ);
                ImageView imageView = holder.d;
                if (struct.LIZJ) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS7S0101000_2(i, holder, 39));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                int i2;
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (this.b) {
                    i2 = R.layout.__res_0x7f0d29a1;
                } else {
                    i2 = R.layout.__res_0x7f0d2950;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
                if (this.b && EnableEditCreationNewCustomTag.getValue()) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(parent.getContext(), R.color.__res_0x7f06011b)));
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C0OEV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c);
            }

            {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(aLambdaS237S0300000_14, "selectType");
                this.a = data;
                this.b = z;
                this.c = aLambdaS237S0300000_14;
            }
        };
        this.LIZJ = r4;
        RecyclerView recyclerView = this.LIZIZ;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(context, 1));
        RecyclerView recyclerView2 = this.LIZIZ;
        RecyclerView recyclerView3 = recyclerView2;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView3 = 0;
        }
        recyclerView3.setAdapter(r4);
        View view2 = this.LIZLLL;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBackground");
        } else {
            view = view2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3402));
    }
}
