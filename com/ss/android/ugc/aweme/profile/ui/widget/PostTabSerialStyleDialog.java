package com.ss.android.ugc.aweme.profile.ui.widget;

import X.C1258404pP;
import X.C20603115cw;
import X.C711402jN;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.infopanel.action.IDuxInfoPanelActionView;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.ui.CustomStaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PostTabSerialStyleDialog extends BottomSheetDialogFragment {
    public static final C20603115cw Companion = new Object() { // from class: X.15cw
    };
    public View bottomView;
    public Function1<? super View, Unit> closeListener;

    private final int getDialogHeight() {
        return MathKt__MathJVMKt.roundToInt(ScreenUtils.getScreenHeight(getActivity()) * 0.7d);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        setPeekHeight(getDialogHeight());
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCancelable(false);
        }
    }

    public final PostTabSerialStyleDialog setCloseListener(Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.closeListener = listener;
        return this;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120a60);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        return dialogOnCreateDialog;
    }

    public final PostTabSerialStyleDialog setBottomActionView(IDuxInfoPanelActionView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.bottomView = view.getView();
        return this;
    }

    private final RecyclerView.LayoutManager getLayoutManager(int i) {
        if (i == 2) {
            return new WrapGridLayoutManager(getContext()) { // from class: com.ss.android.ugc.aweme.profile.ui.widget.PostTabSerialStyleDialog.getLayoutManager.1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return false;
                }
            };
        }
        return new CustomStaggeredGridLayoutManager() { // from class: com.ss.android.ugc.aweme.profile.ui.widget.PostTabSerialStyleDialog.getLayoutManager.2
            @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }
        };
    }

    private final void setPeekHeight(int i) {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        BottomSheetBehavior bottomSheetBehavior;
        View view;
        View view2 = getView();
        CoordinatorLayout.Behavior behavior = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                behavior = layoutParams2.getBehavior();
            }
        } else {
            layoutParams2 = null;
        }
        if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
            bottomSheetBehavior.setPeekHeight(i);
        }
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = i;
        }
    }

    public final void setDemoListAdapter(final RecyclerView recyclerView, final int i) {
        ArrayList arrayList = (ArrayList) C711402jN.LIZ;
        int size = arrayList.size();
        BaseAdapter<Aweme> baseAdapter = new BaseAdapter<Aweme>(i) { // from class: X.0Ljj
            public final int x;

            {
                this.x = i;
            }

            @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewDetachedFromWindow(holder);
                if (holder instanceof C0BCA) {
                    C0BCA c0bca = (C0BCA) holder;
                    TimonTransmit.android_view_View_removeCallbacks(c0bca.itemView, new RunnableC555500Ljl(c0bca.b));
                }
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i2) throws Throwable {
                Context context = null;
                if (this.x == 2) {
                    if (viewGroup != null) {
                        context = viewGroup.getContext();
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2b9e, viewGroup, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C0BCA(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                if (viewGroup != null) {
                    context = viewGroup.getContext();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2b9f, viewGroup, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new C555490Ljk(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i2) {
                UrlModel cover;
                UrlModel cover2 = null;
                if (viewHolder instanceof C555490Ljk) {
                    final C555490Ljk c555490Ljk = (C555490Ljk) viewHolder;
                    List<T> list = this.mItems;
                    Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
                    c555490Ljk.getClass();
                    final Aweme aweme = (Aweme) list.get(i2);
                    Video video = aweme.getVideo();
                    if (video != null) {
                        cover = video.getCover();
                    } else {
                        cover = null;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
                    Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLoad, "load(...)");
                    lightenImageRequestBuilderLoad.into(c555490Ljk.a);
                    lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0Lju
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri, View view, Throwable th) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                            if (imageInfo != null && imageInfo.getWidth() > 0 && imageInfo.getHeight() > 0) {
                                c555490Ljk.a.setAspectRatio(C555610Ljw.LIZ(imageInfo.getWidth(), imageInfo.getHeight(), aweme));
                            }
                        }
                    });
                    String desc = aweme.getDesc();
                    if (C1020003s3.LIZIZ(desc)) {
                        c555490Ljk.b.setVisibility(8);
                    } else {
                        c555490Ljk.b.setVisibility(0);
                        c555490Ljk.b.setText(desc);
                    }
                }
                if (viewHolder instanceof C0BCA) {
                    C0BCA c0bca = (C0BCA) viewHolder;
                    List<T> list2 = this.mItems;
                    Intrinsics.checkNotNullExpressionValue(list2, "getData(...)");
                    c0bca.getClass();
                    Aweme aweme2 = (Aweme) list2.get(i2);
                    RemoteImageView remoteImageView = c0bca.a;
                    Video video2 = aweme2.getVideo();
                    if (video2 != null) {
                        cover2 = video2.getCover();
                    }
                    FrescoHelper.LJIIJJI(cover2, remoteImageView);
                    TimonTransmit.android_view_View_postDelayed(c0bca.itemView, new RunnableC555500Ljl(c0bca.b), 1350L);
                }
            }
        };
        if (size >= 10) {
            baseAdapter.setData(arrayList);
        } else {
            baseAdapter.setData(C711402jN.LIZ(getContext()));
        }
        recyclerView.setLayoutManager(getLayoutManager(i));
        recyclerView.setAdapter(baseAdapter);
        TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.15cv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setDemoListAdapter(recyclerView, 1);
            }
        }, 1500L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o2_);
        Intrinsics.checkNotNull(recyclerView);
        setDemoListAdapter(recyclerView, 2);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s2__res_0x7f0a7d80);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dxd);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b3_);
        if (viewGroup != null) {
            viewGroup.addView(this.bottomView, new FrameLayout.LayoutParams(-1, -2));
        }
        C1258404pP.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS926S0100000_42(this, 466));
        C1258404pP.LIZJ(frameLayout, new ALambdaS497S0200000_24(frameLayout, this, 128));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2b9d, viewGroup, false);
    }
}
