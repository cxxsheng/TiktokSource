package com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.select;

import X.C20578215Xl;
import X.C20579615Xz;
import X.C20596815bv;
import X.C782510Ug2;
import X.C791700Uur;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS54S0200000_42;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils;
import com.bytedance.android.ui.ec.widget.titlebar.ECTitleBar;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LiveFlashSelectDialogFragment extends ECBaseDialogFragment<C20596815bv> {
    public static final C20578215Xl Companion = new Object() { // from class: X.15Xl
    };
    public Function1<? super String, Unit> callback;
    public C20579615Xz eventHelper;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public List<C791700Uur> itemList = new ArrayList();
    public String property = "";

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public int getAnimationType() {
        return 3;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0dd0;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/livecommerce/broadcast/ui/flash/select/LiveFlashSelectDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveFlashSelectDialogFragment";
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public ViewGroup.MarginLayoutParams newContentLayoutParams() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) (ECDisplayUtils.LIZ(getContext()) * getContentHeightRatio()));
        layoutParams.gravity = 80;
        return layoutParams;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        ECTitleBar eCTitleBar = (ECTitleBar) _$_findCachedViewById(R.id.title_bar);
        if (eCTitleBar != null) {
            String string = getString(R.string.__res_0x7f112842, this.property);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            eCTitleBar.setTitleText(string);
            eCTitleBar.setLeftIconClickListener(new ACListenerS40S0100000_2(this, 811));
        }
        View view2 = this.mContentView;
        if (view2 != null && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.spn)) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            final List<C791700Uur> list = this.itemList;
            final ACListenerS54S0200000_42 aCListenerS54S0200000_42 = new ACListenerS54S0200000_42(this, recyclerView, 1);
            recyclerView.setAdapter(new RecyclerView.Adapter<C782510Ug2>(list, aCListenerS54S0200000_42) { // from class: X.0Uuq
                public final List<C791700Uur> a;
                public final View.OnClickListener b;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.a.size();
                }

                {
                    Intrinsics.checkNotNullParameter(list, "dataList");
                    Intrinsics.checkNotNullParameter(aCListenerS54S0200000_42, "onItemClickListener");
                    this.a = list;
                    this.b = aCListenerS54S0200000_42;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    return new C782510Ug2(PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0dc2, parent, false));
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    int i2;
                    int i3;
                    C782510Ug2 holder = (C782510Ug2) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    C791700Uur c791700Uur = this.a.get(i);
                    TextView textView = holder.a;
                    textView.setText(c791700Uur.LIZ);
                    Context context = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (c791700Uur.LIZIZ) {
                        i2 = R.color.__res_0x7f060a55;
                    } else {
                        i2 = R.color.__res_0x7f060a71;
                    }
                    textView.setTextColor(PluginResourcesKt.color(context, i2));
                    ImageView imageView = holder.b;
                    if (c791700Uur.LIZIZ) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    imageView.setVisibility(i3);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, this.b);
                }
            });
        }
        C20579615Xz c20579615Xz = this.eventHelper;
        if (c20579615Xz != null) {
            String str = this.property;
            final String str2 = c20579615Xz.LIZ;
            final String str3 = c20579615Xz.LIZIZ;
            final String str4 = c20579615Xz.LIZJ;
            ECEventV3 eCEventV3 = new ECEventV3(str2, str3, str4) { // from class: X.15Xk
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("livesdk_create_product_buynow_attribute_show");
                    Intrinsics.checkNotNullParameter(str4, "productType");
                    LIZLLL("anchor_id", str2);
                    LIZLLL("room_id", str3);
                    LIZLLL("live_product_type", str4);
                }
            };
            if (str == null) {
                str = "";
            }
            eCEventV3.LIZLLL("attribute_name", str);
            eCEventV3.LJII();
        }
    }

    public final void show(Context context, String property, List<String> detailList, String str, C20579615Xz c20579615Xz, Function1<? super String, Unit> callback) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(detailList, "detailList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.eventHelper = c20579615Xz;
        this.callback = callback;
        this.property = property;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(detailList, 10));
        for (String str2 : detailList) {
            arrayList.add(new C791700Uur(str2, Intrinsics.areEqual(str2, str)));
        }
        this.itemList = arrayList;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            show(supportFragmentManager, "LiveFlashSelectDialog");
        }
    }
}
