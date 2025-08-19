package com.ss.android.ugc.aweme.sticker.prop.widget;

import X.C08SH;
import X.C1342040kv1;
import X.C1343310kx4;
import X.C823730WCy;
import X.InterfaceC1342270kvO;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerListBean;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailViewModel;
import com.ss.android.ugc.aweme.sticker.prop.widget.StickerSelectorWidget;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class StickerSelectorWidget implements InterfaceC1342270kvO<NewFaceStickerListBean> {
    public final FragmentActivity a;
    public final StickerPropDetailViewModel b;
    public final boolean c;
    public final Bundle d;
    public ViewStub e;
    public GridView f;
    public View g;
    public final Lazy h;
    public String i;
    public List<String> j;

    @Override // X.InterfaceC1342270kvO
    public final boolean LIZIZ(NewFaceStickerBean newFaceStickerBean) {
        return C1342040kv1.LIZIZ(newFaceStickerBean);
    }

    @Override // X.InterfaceC1342490kvk
    public final void LIZ(ViewGroup container) {
        List<String> list;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(container, "container");
        ViewStub viewStub = new ViewStub(container.getContext());
        viewStub.setLayoutResource(R.layout.__res_0x7f0d2112);
        this.e = viewStub;
        container.addView(viewStub, new ViewGroup.LayoutParams(-1, -2));
        String string = this.d.getString("from_anchor_prop_id");
        if (string == null) {
            string = "";
        }
        this.i = string;
        String string2 = this.d.getString("sticker_id");
        if (string2 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            list = CollectionsKt___CollectionsKt.toList(listSplit$default);
        } else {
            list = null;
        }
        this.j = list;
    }

    @Override // X.InterfaceC1342270kvO
    public final void render(NewFaceStickerListBean newFaceStickerListBean) {
        boolean z;
        int iIndexOf;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        List<String> list;
        NewFaceStickerListBean data = newFaceStickerListBean;
        Intrinsics.checkNotNullParameter(data, "data");
        List<NewFaceStickerBean> list2 = data.mStickers;
        if (list2 != null && !list2.isEmpty()) {
            List<NewFaceStickerBean> mStickers = data.mStickers;
            Intrinsics.checkNotNullExpressionValue(mStickers, "mStickers");
            if ((mStickers instanceof Collection) && mStickers.isEmpty()) {
                list = this.j;
                z = list == null ? true : true;
            } else {
                Iterator<T> it = mStickers.iterator();
                while (it.hasNext()) {
                    if (((NewFaceStickerBean) it.next()).commerceSticker != null) {
                        break;
                    }
                }
                list = this.j;
                if ((list == null && list.size() == 1 && data.mStickers.size() > 1) || this.i.length() <= 0) {
                    z = false;
                }
            }
            List<NewFaceStickerBean> mStickers2 = data.mStickers;
            Intrinsics.checkNotNullExpressionValue(mStickers2, "mStickers");
            GridView gridView = null;
            if (z && this.i.length() != 0 && mStickers2.size() != 1) {
                Iterator<T> it2 = mStickers2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (StringsKt__StringsJVMKt.equals$default(((NewFaceStickerBean) next).id, this.i, false, 2, null)) {
                        if (next != null) {
                            iIndexOf = mStickers2.indexOf(next);
                        }
                    }
                }
                iIndexOf = 0;
            } else {
                iIndexOf = 0;
            }
            Iterator<NewFaceStickerBean> it3 = data.mStickers.iterator();
            while (it3.hasNext()) {
                it3.next().mIsSelect = false;
            }
            data.mStickers.get(iIndexOf).mIsSelect = true;
            if (data.mStickers.size() > 1 && !z) {
                ViewStub viewStub = this.e;
                if (viewStub != null && this.g == null) {
                    View viewInflate = viewStub.inflate();
                    Intrinsics.checkNotNull(viewInflate);
                    this.g = viewInflate;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.y3_);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    GridView gridView2 = (GridView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    this.f = gridView2;
                    if (gridView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("gridView");
                        gridView2 = null;
                    }
                    gridView2.setAdapter((ListAdapter) this.h.getValue());
                    GridView gridView3 = this.f;
                    if (gridView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("gridView");
                        gridView3 = null;
                    }
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(gridView3, new C823730WCy(new AdapterView.OnItemClickListener() { // from class: X.0kx3
                        @Override // android.widget.AdapterView.OnItemClickListener
                        public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                            if (i == ((C1343310kx4) this.a.h.getValue()).c) {
                                return;
                            }
                            C1343310kx4 c1343310kx4 = (C1343310kx4) this.a.h.getValue();
                            List<NewFaceStickerBean> list3 = c1343310kx4.a;
                            if (list3 != null && i < ((ArrayList) list3).size()) {
                                Iterator it4 = ((ArrayList) c1343310kx4.a).iterator();
                                while (it4.hasNext()) {
                                    ((NewFaceStickerBean) it4.next()).mIsSelect = false;
                                }
                                ((NewFaceStickerBean) ((ArrayList) c1343310kx4.a).get(i)).mIsSelect = true;
                                c1343310kx4.c = i;
                                c1343310kx4.notifyDataSetChanged();
                            }
                            StickerSelectorWidget stickerSelectorWidget = this.a;
                            StickerPropDetailViewModel stickerPropDetailViewModel = stickerSelectorWidget.b;
                            Object obj = ((ArrayList) ((C1343310kx4) stickerSelectorWidget.h.getValue()).a).get(i);
                            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                            stickerPropDetailViewModel.fl1(i, (NewFaceStickerBean) obj);
                        }
                    }));
                    if (this.c) {
                        View view = this.g;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("contentView");
                            view = null;
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z2n);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                        }
                        View view2 = this.g;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("contentView");
                            view2 = null;
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.y3__res_0x7f0aa38f);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                marginLayoutParams.topMargin = C08SH.LIZ(16);
                                marginLayoutParams.height = -2;
                            }
                        }
                    }
                }
                GridView gridView4 = this.f;
                if (gridView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gridView");
                    gridView4 = null;
                }
                gridView4.setNumColumns(data.mStickers.size());
                int size = data.mStickers.size();
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((((int) UIUtils.dip2Px(this.a, 44.0f)) * size) + (((int) UIUtils.dip2Px(this.a, 16.0f)) * size), -2);
                layoutParams2.gravity = 16;
                GridView gridView5 = this.f;
                if (gridView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gridView");
                } else {
                    gridView = gridView5;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gridView, layoutParams2);
                C1343310kx4 c1343310kx4 = (C1343310kx4) this.h.getValue();
                List<NewFaceStickerBean> list3 = data.mStickers;
                c1343310kx4.getClass();
                if (list3 != null && list3.size() != 0) {
                    ((ArrayList) c1343310kx4.a).clear();
                    ((ArrayList) c1343310kx4.a).addAll(list3);
                    c1343310kx4.notifyDataSetChanged();
                }
            }
            StickerPropDetailViewModel stickerPropDetailViewModel = this.b;
            NewFaceStickerBean newFaceStickerBean = data.mStickers.get(iIndexOf);
            Intrinsics.checkNotNullExpressionValue(newFaceStickerBean, "get(...)");
            stickerPropDetailViewModel.fl1(iIndexOf, newFaceStickerBean);
        }
    }

    public StickerSelectorWidget(FragmentActivity context, StickerPropDetailViewModel viewModel, boolean z, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.a = context;
        this.b = viewModel;
        this.c = z;
        this.d = bundle;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 654));
        this.i = "";
    }
}
