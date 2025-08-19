package com.bytedance.android.shopping.commentfeed.view;

import X.AbstractC20568415Tr;
import X.C08KR;
import X.C08KS;
import X.C08KU;
import X.C0DXR;
import X.C15TE;
import X.C15TF;
import X.C15UV;
import X.C15VY;
import X.C15W1;
import X.C15W2;
import X.C15WL;
import X.C20572315Ve;
import X.C20573915Vu;
import X.C20574215Vx;
import X.C20574415Vz;
import X.C342940DPt;
import X.C344770DWu;
import X.C357840Dtj;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.response.ECCommentVideo;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentPhotoDTO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.commentfeed.HorizontalRecyclerView;
import com.bytedance.android.shopping.commentfeed.model.CommentFragmentParams;
import com.bytedance.android.shopping.commentfeed.widget.CommentImageIndicatorNumView;
import com.bytedance.android.shopping.commentfeed.widget.CommentIndicatorLayout;
import com.bytedance.android.shopping.commentfeed.widget.CommentItemDiggView;
import com.bytedance.android.shopping.commentfeed.widget.ECExpandableTextView;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes38.dex */
public final class CommentItemFragment extends AbsFragment {
    public static final /* synthetic */ int w = 0;
    public HorizontalRecyclerView d;
    public TextView e;
    public ECExpandableTextView f;
    public CommentItemDiggView g;
    public CommentImageIndicatorNumView h;
    public CommentIndicatorLayout j;
    public View k;
    public PromotionProductCommentDTO o;
    public int p;
    public long q;
    public C20572315Ve r;
    public boolean s;
    public final ViewModelLazy c = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C344770DWu.class), new ALambdaS838S0100000_7((Fragment) this, 547), AFLambdaS340S0000000_42.get$arr$(18));
    public String l = "click";

    /* renamed from: m, reason: collision with root package name */
    public final List<C08KU> f7089m = new ArrayList();
    public final List<C08KR> n = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final HashSet<Integer> f7090t = new HashSet<>();
    public final C20574215Vx u = new C15VY() { // from class: X.15Vx
        @Override // X.C15VY
        public final void LIZ() {
            this.LIZ.vV(false);
        }

        @Override // X.C15VY
        public final void LIZIZ() {
            this.LIZ.vV(true);
        }

        @Override // X.C15VY
        public final void onPlayCompleted(int i) {
            int itemCount;
            this.LIZ.vV(true);
            C20572315Ve c20572315Ve = this.LIZ.r;
            if (c20572315Ve != null) {
                itemCount = c20572315Ve.getItemCount();
            } else {
                itemCount = 0;
            }
            HorizontalRecyclerView horizontalRecyclerView = null;
            if (i >= itemCount - 1 && i > 0) {
                HorizontalRecyclerView horizontalRecyclerView2 = this.LIZ.d;
                if (horizontalRecyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaContentRecyclerView");
                } else {
                    horizontalRecyclerView = horizontalRecyclerView2;
                }
                horizontalRecyclerView.smoothScrollToPosition(0);
                return;
            }
            HorizontalRecyclerView horizontalRecyclerView3 = this.LIZ.d;
            if (horizontalRecyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaContentRecyclerView");
            } else {
                horizontalRecyclerView = horizontalRecyclerView3;
            }
            horizontalRecyclerView.smoothScrollToPosition(i + 1);
        }

        @Override // X.C15VY
        public final void LIZJ(float f, int i) {
            Iterator it = ((ArrayList) this.LIZ.n).iterator();
            while (it.hasNext()) {
                ((C08KR) it.next()).LIZ(f, i);
            }
        }
    };
    public final C15W2 v = new C08KU() { // from class: X.15W2
        @Override // X.C08KU
        public final void onItemSelected(int i) {
            HorizontalRecyclerView horizontalRecyclerView = this.a.d;
            if (horizontalRecyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaContentRecyclerView");
                horizontalRecyclerView = null;
            }
            horizontalRecyclerView.smoothScrollToPosition(i);
        }
    };

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/commentfeed/view/CommentItemFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CommentItemFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        onVisibilityChange(false);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (getUserVisibleHint()) {
            onVisibilityChange(true);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((ArrayList) this.f7089m).clear();
        ((ArrayList) this.n).clear();
        C20572315Ve c20572315Ve = this.r;
        if (c20572315Ve != null) {
            int size = c20572315Ve.g.size();
            for (int i = 0; i < size; i++) {
                C20573915Vu c20573915VuValueAt = c20572315Ve.g.valueAt(i);
                if (c20573915VuValueAt != null) {
                    c20573915VuValueAt.h2();
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (isResumed()) {
            onVisibilityChange(z);
        }
    }

    public final void uV(C08KU listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.f7089m).add(listener);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        CommentFragmentParams commentFragmentParams;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("comment_item");
        }
        if ((serializable instanceof CommentFragmentParams) && (commentFragmentParams = (CommentFragmentParams) serializable) != null) {
            this.o = commentFragmentParams.getComment();
            this.p = commentFragmentParams.getCurIndex();
        }
    }

    public final void vV(boolean z) {
        int i;
        int i2;
        TextView textView = this.e;
        CommentItemDiggView commentItemDiggView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
            textView = null;
        }
        int i3 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        ECExpandableTextView eCExpandableTextView = this.f;
        if (eCExpandableTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCommentContent");
            eCExpandableTextView = null;
        }
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        eCExpandableTextView.setVisibility(i2);
        CommentItemDiggView commentItemDiggView2 = this.g;
        if (commentItemDiggView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentDiggView");
        } else {
            commentItemDiggView = commentItemDiggView2;
        }
        if (!z) {
            i3 = 8;
        }
        commentItemDiggView.setVisibility(i3);
    }

    public final void onVisibilityChange(boolean z) {
        int iLJI;
        String str;
        int iValueOf;
        int size;
        List<PromotionVideoInfo> videos;
        List<PromotionProductCommentPhotoDTO> photos;
        AbstractC20568415Tr abstractC20568415Tr;
        C20573915Vu c20573915Vu;
        C20573915Vu c20573915Vu2;
        if (z) {
            this.q = System.currentTimeMillis();
            C344770DWu c344770DWu = (C344770DWu) this.c.getValue();
            if (c344770DWu == null || this.p != c344770DWu.c) {
                this.l = "draw";
            }
            Context context = getContext();
            String str2 = this.l;
            C15W1 c15w1 = new C15W1();
            c15w1.a = str2;
            C342940DPt.LIZ(c15w1, context);
        } else if (this.s) {
            Context context2 = getContext();
            long jCurrentTimeMillis = System.currentTimeMillis() - this.q;
            String str3 = this.l;
            C20574415Vz c20574415Vz = new C20574415Vz();
            c20574415Vz.b = str3;
            c20574415Vz.a = jCurrentTimeMillis;
            C342940DPt.LIZ(c20574415Vz, context2);
            Iterator<Integer> it = this.f7090t.iterator();
            int i = 1;
            while (it.hasNext()) {
                int iIntValue = it.next().intValue() + 1;
                if (iIntValue > i) {
                    i = iIntValue;
                }
            }
            Context context3 = getContext();
            C20572315Ve c20572315Ve = this.r;
            if (c20572315Ve != null && (abstractC20568415Tr = (AbstractC20568415Tr) CollectionsKt___CollectionsKt.firstOrNull((List) c20572315Ve.d)) != null) {
                iLJI = abstractC20568415Tr.LJI();
            } else {
                iLJI = -1;
            }
            PromotionProductCommentDTO promotionProductCommentDTO = this.o;
            String str4 = this.l;
            int i2 = this.p + 1;
            C15UV c15uv = new C15UV();
            c15uv.g = str4;
            if (iLJI == 2) {
                str = "picture";
            } else {
                str = UGCMonitor.TYPE_VIDEO;
            }
            c15uv.a = str;
            c15uv.c = Integer.valueOf(i2);
            if (promotionProductCommentDTO != null && (photos = promotionProductCommentDTO.getPhotos()) != null) {
                iValueOf = Integer.valueOf(photos.size());
            } else {
                iValueOf = 0;
            }
            c15uv.d = iValueOf;
            if (promotionProductCommentDTO != null && (videos = promotionProductCommentDTO.getVideos()) != null) {
                size = videos.size();
            } else {
                size = 0;
            }
            c15uv.e = Integer.valueOf(size);
            c15uv.f = Integer.valueOf(i);
            C342940DPt.LIZ(c15uv, context3);
        }
        this.s = z;
        C20572315Ve c20572315Ve2 = this.r;
        if (c20572315Ve2 != null) {
            int size2 = ((ArrayList) c20572315Ve2.d).size();
            for (int i3 = 0; i3 < size2; i3++) {
                if (z) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = c20572315Ve2.b.findViewHolderForLayoutPosition(i3);
                    if ((viewHolderFindViewHolderForLayoutPosition instanceof C20573915Vu) && (c20573915Vu2 = (C20573915Vu) viewHolderFindViewHolderForLayoutPosition) != null) {
                        c20573915Vu2.attachToWindow();
                    }
                } else {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition2 = c20572315Ve2.b.findViewHolderForLayoutPosition(i3);
                    if ((viewHolderFindViewHolderForLayoutPosition2 instanceof C20573915Vu) && (c20573915Vu = (C20573915Vu) viewHolderFindViewHolderForLayoutPosition2) != null) {
                        c20573915Vu.detachFromWindow();
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v24, types: [X.15W0] */
    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        boolean zBooleanValue;
        long jLongValue;
        int size;
        int size2;
        int size3;
        int size4;
        int size5;
        boolean z;
        boolean z2;
        int size6;
        ECCommentVideo eCCommentVideo;
        List<ECCommentVideo> videosV2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gsr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (HorizontalRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gss);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gsq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (ECExpandableTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gvg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (CommentItemDiggView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gvk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.j = (CommentIndicatorLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gs1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = (CommentImageIndicatorNumView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gsi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        final PagerSnapHelper pagerSnapHelper = new PagerSnapHelper();
        HorizontalRecyclerView horizontalRecyclerView = this.d;
        if (horizontalRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaContentRecyclerView");
            horizontalRecyclerView = null;
        }
        pagerSnapHelper.attachToRecyclerView(horizontalRecyclerView);
        HorizontalRecyclerView horizontalRecyclerView2 = this.d;
        if (horizontalRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaContentRecyclerView");
            horizontalRecyclerView2 = null;
        }
        horizontalRecyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        HorizontalRecyclerView horizontalRecyclerView3 = this.d;
        if (horizontalRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaContentRecyclerView");
            horizontalRecyclerView3 = null;
        }
        final ?? r1 = new C15WL() { // from class: X.15W0
            @Override // X.C15WL
            public final void LIZIZ() {
            }

            @Override // X.C15WL
            public final void onScrolled(int i) {
                Iterator it = ((ArrayList) this.LIZ.f7089m).iterator();
                while (it.hasNext()) {
                    ((C08KU) it.next()).onItemSelected(i);
                }
            }

            @Override // X.C15WL
            public final void onPageSelected(int i) {
                Iterator it = ((ArrayList) this.LIZ.f7089m).iterator();
                while (it.hasNext()) {
                    ((C08KU) it.next()).onItemSelected(i);
                }
                this.LIZ.f7090t.add(Integer.valueOf(i));
            }
        };
        horizontalRecyclerView3.addOnScrollListener(new RecyclerView.OnScrollListener(pagerSnapHelper, r1) { // from class: X.15WK
            public final SnapHelper a;
            public final C15WL b;
            public int c;
            public int d;

            {
                Intrinsics.checkNotNullParameter(pagerSnapHelper, "snapHelper");
                this.a = pagerSnapHelper;
                this.b = r1;
                this.c = -1;
                this.d = -1;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                int position;
                View viewFindSnapView;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, i);
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager != null && (viewFindSnapView = this.a.findSnapView(layoutManager)) != null) {
                    position = layoutManager.getPosition(viewFindSnapView);
                } else {
                    position = 0;
                }
                C15WL c15wl = this.b;
                if (c15wl != null) {
                    c15wl.LIZIZ();
                }
                if (i == 0 && this.c != position) {
                    this.c = position;
                    C15WL c15wl2 = this.b;
                    if (c15wl2 != null) {
                        c15wl2.onPageSelected(position);
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                int position;
                View viewFindSnapView;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, i, i2);
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager != null && (viewFindSnapView = this.a.findSnapView(layoutManager)) != null) {
                    position = layoutManager.getPosition(viewFindSnapView);
                } else {
                    position = 0;
                }
                if (this.d != position) {
                    this.d = position;
                    C15WL c15wl = this.b;
                    if (c15wl != null) {
                        c15wl.onScrolled(position);
                    }
                }
            }
        });
        PromotionProductCommentDTO promotionProductCommentDTO = this.o;
        if (promotionProductCommentDTO != null) {
            TextView textView = this.e;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
                textView = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            sb.append(promotionProductCommentDTO.getUserName());
            textView.setText(StringBuilderCache.release(sb));
            ECExpandableTextView eCExpandableTextView = this.f;
            if (eCExpandableTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCommentContent");
                eCExpandableTextView = null;
            }
            String content = promotionProductCommentDTO.getContent();
            if (content == null) {
                content = "";
            }
            eCExpandableTextView.setContentText(content);
            CommentItemDiggView commentItemDiggView = this.g;
            if (commentItemDiggView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentDiggView");
                commentItemDiggView = null;
            }
            C344770DWu c344770DWu = (C344770DWu) this.c.getValue();
            Long id = promotionProductCommentDTO.getId();
            if (id != null) {
                string = id.toString();
            } else {
                string = null;
            }
            Boolean liked = promotionProductCommentDTO.getLiked();
            if (liked != null) {
                zBooleanValue = liked.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Long likes = promotionProductCommentDTO.getLikes();
            if (likes != null) {
                jLongValue = likes.longValue();
            } else {
                jLongValue = 0;
            }
            C0DXR c0dxr = new C0DXR(jLongValue, string, this.l, zBooleanValue);
            commentItemDiggView.getClass();
            commentItemDiggView.c = c0dxr;
            commentItemDiggView.d = c344770DWu;
            commentItemDiggView.LIZ(c0dxr.LIZJ, c0dxr.LIZIZ);
            final CommentImageIndicatorNumView commentImageIndicatorNumView = this.h;
            if (commentImageIndicatorNumView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentImageIndicatorNum");
                commentImageIndicatorNumView = null;
            }
            commentImageIndicatorNumView.getClass();
            List<PromotionProductCommentPhotoDTO> photos = promotionProductCommentDTO.getPhotos();
            if (photos != null) {
                size = photos.size();
            } else {
                size = 0;
            }
            commentImageIndicatorNumView.b = size;
            List<PromotionVideoInfo> videos = promotionProductCommentDTO.getVideos();
            if (videos != null) {
                size2 = videos.size();
            } else {
                size2 = 0;
            }
            if (commentImageIndicatorNumView.b > 1 && size2 <= 0) {
                commentImageIndicatorNumView.setVisibility(0);
                TextView textView2 = commentImageIndicatorNumView.a;
                Context context = commentImageIndicatorNumView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView2.setText(PluginResourcesKt.pluginResources(context).getString(R.string.__res_0x7f11834f, ProfileManager.VERSION, String.valueOf(commentImageIndicatorNumView.b)));
                uV(new C08KU() { // from class: X.15Vy
                    @Override // X.C08KU
                    public final void onItemSelected(int i) {
                        CommentImageIndicatorNumView commentImageIndicatorNumView2 = commentImageIndicatorNumView;
                        int i2 = i + 1;
                        if (i2 >= 0 && i2 <= commentImageIndicatorNumView2.b) {
                            commentImageIndicatorNumView2.setVisibility(0);
                            TextView textView3 = commentImageIndicatorNumView2.a;
                            Context context2 = commentImageIndicatorNumView2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            textView3.setText(PluginResourcesKt.pluginResources(context2).getString(R.string.__res_0x7f11834f, String.valueOf(i2), String.valueOf(commentImageIndicatorNumView2.b)));
                            return;
                        }
                        commentImageIndicatorNumView2.setVisibility(8);
                    }
                });
            } else {
                commentImageIndicatorNumView.setVisibility(4);
            }
            CommentIndicatorLayout commentIndicatorLayout = this.j;
            if (commentIndicatorLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicatorLayout");
                commentIndicatorLayout = null;
            }
            C15W2 c15w2 = this.v;
            commentIndicatorLayout.getClass();
            List<PromotionProductCommentPhotoDTO> photos2 = promotionProductCommentDTO.getPhotos();
            if (photos2 != null) {
                size3 = photos2.size();
            } else {
                size3 = 0;
            }
            commentIndicatorLayout.b = size3;
            List<PromotionProductCommentPhotoDTO> photos3 = promotionProductCommentDTO.getPhotos();
            if (photos3 != null) {
                size4 = photos3.size();
            } else {
                size4 = 0;
            }
            List<PromotionVideoInfo> videos2 = promotionProductCommentDTO.getVideos();
            if (videos2 != null) {
                size5 = videos2.size();
            } else {
                size5 = 0;
            }
            commentIndicatorLayout.c = size5;
            commentIndicatorLayout.b = size4 + size5;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(commentIndicatorLayout);
            if (commentIndicatorLayout.b <= 1) {
                commentIndicatorLayout.setVisibility(8);
            } else {
                ((ArrayList) commentIndicatorLayout.a).clear();
                commentIndicatorLayout.setVisibility(0);
                int i = commentIndicatorLayout.b;
                for (int i2 = 0; i2 < i; i2++) {
                    List<C08KS> list = commentIndicatorLayout.a;
                    Context context2 = commentIndicatorLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    ((ArrayList) list).add(new C08KS(context2));
                }
                Iterator it = ((ArrayList) commentIndicatorLayout.a).iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C08KS c08ks = (C08KS) next;
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    if (i3 != ((ArrayList) commentIndicatorLayout.a).size() - 1) {
                        layoutParams.setMargins(0, 0, C357840Dtj.LIZIZ(4), 0);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c08ks, layoutParams);
                    if (i3 < commentIndicatorLayout.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i3 == 0 && !z) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c08ks.setIndicatorSelected(z2);
                    c08ks.c = c15w2;
                    c08ks.b = i3;
                    commentIndicatorLayout.addView(c08ks);
                    i3 = i4;
                }
                uV(commentIndicatorLayout);
                ((ArrayList) this.n).add(commentIndicatorLayout);
            }
            HorizontalRecyclerView horizontalRecyclerView4 = this.d;
            if (horizontalRecyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaContentRecyclerView");
                horizontalRecyclerView4 = null;
            }
            C20572315Ve c20572315Ve = new C20572315Ve(this, horizontalRecyclerView4, this.u);
            List<PromotionVideoInfo> videos3 = promotionProductCommentDTO.getVideos();
            if (videos3 != null) {
                int i5 = 0;
                for (Object obj : videos3) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    PromotionVideoInfo promotionVideoInfo = (PromotionVideoInfo) obj;
                    if (c20572315Ve.f && (videosV2 = promotionProductCommentDTO.getVideosV2()) != null) {
                        eCCommentVideo = (ECCommentVideo) CollectionsKt___CollectionsKt.getOrNull(videosV2, i5);
                    } else {
                        eCCommentVideo = null;
                    }
                    ((ArrayList) c20572315Ve.d).add(new C15TE(promotionVideoInfo, 0L, (CommentNodeVO) null, false, i5, 0, 0, eCCommentVideo, 238));
                    i5 = i6;
                }
            }
            List<PromotionVideoInfo> videos4 = promotionProductCommentDTO.getVideos();
            if (videos4 != null) {
                size6 = videos4.size();
            } else {
                size6 = 0;
            }
            c20572315Ve.e = size6;
            List<PromotionProductCommentPhotoDTO> photos4 = promotionProductCommentDTO.getPhotos();
            if (photos4 != null) {
                int i7 = 0;
                for (Object obj2 : photos4) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ((ArrayList) c20572315Ve.d).add(new C15TF((PromotionProductCommentPhotoDTO) obj2, 0L, null, false, c20572315Ve.e + i7, 0, 0, 238, 0));
                    i7 = i8;
                }
            }
            c20572315Ve.notifyDataSetChanged();
            this.r = c20572315Ve;
            HorizontalRecyclerView horizontalRecyclerView5 = this.d;
            if (horizontalRecyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaContentRecyclerView");
                horizontalRecyclerView5 = null;
            }
            horizontalRecyclerView5.setAdapter(this.r);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0cf6, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
