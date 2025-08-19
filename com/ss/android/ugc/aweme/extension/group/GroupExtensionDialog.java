package com.ss.android.ugc.aweme.extension.group;

import X.C1300404wB;
import X.C16YO;
import X.C1827790xYU;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.extension.group.GroupExtensionDialog;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class GroupExtensionDialog extends BottomSheetDialog {
    public static final C1300404wB Companion = new Object() { // from class: X.04wB
    };
    public final List<C16YO<?>> items;
    public final String title;

    public final List<C16YO<?>> getItems() {
        return this.items;
    }

    public final String getTitle() {
        return this.title;
    }

    public final C1827790xYU build(ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), R.layout.__res_0x7f0d1fa1, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1827790xYU(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public final void adjustWindowHeight(Window window) {
        if (window == null) {
            return;
        }
        int screenHeight = UIUtils.getScreenHeight(getContext()) - UIUtils.getStatusBarHeight(getContext());
        if (screenHeight == 0) {
            screenHeight = -1;
        }
        window.setLayout(-1, screenHeight);
        window.setGravity(80);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        window.setAttributes(attributes);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1fa0);
        View viewFindViewById = findViewById(R.id.mra);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.z1w);
        TextView textView = (TextView) findViewById(R.id.yb3);
        if (StringUtilsKt.isNonNullOrEmpty(this.title) && textView != null) {
            textView.setText(this.title);
        }
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 1990));
        }
        setCanceledOnTouchOutside(true);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            final List<C16YO<?>> list = this.items;
            recyclerView.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>(this, list) { // from class: X.0xYV
                public final List<C16YO<?>> a;
                public final /* synthetic */ GroupExtensionDialog b;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.a.size();
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(list, "items");
                    this.b = this;
                    this.a = list;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    return this.b.build(parent);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (i < 0 || i > this.a.size() || !(holder instanceof C1827790xYU)) {
                        return;
                    }
                    C1827790xYU c1827790xYU = (C1827790xYU) holder;
                    int i2 = i + 1;
                    C16YO<?> item = this.a.get(i);
                    c1827790xYU.getClass();
                    Intrinsics.checkNotNullParameter(item, "item");
                    c1827790xYU.e = i2;
                    IAVPublishExtension<?> iAVPublishExtension = item.LIZIZ;
                    if (iAVPublishExtension instanceof IGroupPublishExtension.SubExtension) {
                        c1827790xYU.d = item;
                        ((IGroupPublishExtension.SubExtension) iAVPublishExtension).onShow(i2);
                        IGroupPublishExtension.SubExtension subExtension = (IGroupPublishExtension.SubExtension) iAVPublishExtension;
                        subExtension.bindIcon(c1827790xYU.c);
                        subExtension.bindTitle(c1827790xYU.a);
                        subExtension.bindSubTitle(c1827790xYU.b);
                        return;
                    }
                    throw new IllegalStateException("extension should implement SubExtension");
                }
            });
        }
        adjustRecyclerViewHeight(recyclerView, this.items.size());
        adjustWindowHeight(getWindow());
    }

    public final void adjustRecyclerViewHeight(RecyclerView recyclerView, int i) {
        if (recyclerView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (i > 7) {
            marginLayoutParams.height = (int) UIUtils.dip2Px(getContext(), 422.0f);
        } else if (i <= 4) {
            marginLayoutParams.height = (int) UIUtils.dip2Px(getContext(), 250.0f);
            recyclerView.setPadding(0, 0, 0, 0);
        } else {
            marginLayoutParams.height = -2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, marginLayoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GroupExtensionDialog(Context context, List<? extends C16YO<?>> items, String str) {
        super(context, R.style.__res_0x7f120736);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.title = str;
    }
}
