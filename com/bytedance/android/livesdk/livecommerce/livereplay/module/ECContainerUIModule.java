package com.bytedance.android.livesdk.livecommerce.livereplay.module;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProvider;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.livereplay.presenter.ECContainerUIPresenter;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECContainerUIModule extends QUIModule {
    public final String a;
    public final ViewModelProvider.Factory b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECContainerUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ECContainerUIPresenter(this.a, this.b);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((view instanceof RecyclerView) && (recyclerView = (RecyclerView) view) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0OEK
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    C1AJ2 c1aj2;
                    PagedList pagedListLLLLIL;
                    C620830OGo c620830OGo;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childLayoutPosition = parent.getChildLayoutPosition(view2);
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if ((adapter instanceof C0OHB) && (c1aj2 = (C1AJ2) adapter) != null && (pagedListLLLLIL = c1aj2.LLLLIL()) != null && (c620830OGo = (C620830OGo) pagedListLLLLIL.get(childLayoutPosition)) != null && c620830OGo.d) {
                        return;
                    }
                    if (C0OEQ.LIZIZ(this.a.a)) {
                        if (childLayoutPosition == 0) {
                            outRect.left = UtilityKotlinExtentionsKt.LIZJ(12);
                        }
                        outRect.right = UtilityKotlinExtentionsKt.LIZJ(12);
                        return;
                    }
                    outRect.left = UtilityKotlinExtentionsKt.LIZJ(12);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECContainerUIModule(String enterFrom, ViewModelProvider.Factory factory) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.a = enterFrom;
        this.b = factory;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        RecyclerView recyclerView = new RecyclerView(context);
        recyclerView.setId(R.id.wm__res_0x7f0a9433);
        SceneContextHookUtil.setViewInvokePoint(recyclerView, "com.bytedance.android.livesdk.livecommerce.livereplay.module.ECContainerUIModule.onCreateView()");
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.setMargins(0, UtilityKotlinExtentionsKt.LIZJ(13), 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, marginLayoutParams);
        return recyclerView;
    }
}
