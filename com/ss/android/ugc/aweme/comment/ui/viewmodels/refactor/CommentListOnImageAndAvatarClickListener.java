package com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor;

import X.C1037980d0b;
import X.C1043750d9u;
import X.C1046790dEo;
import X.C1047160dFP;
import X.C1048920dIF;
import X.C1052020dNF;
import X.C1052540dO5;
import X.C1052590dOA;
import X.C1053000dOp;
import X.C1065530dj2;
import X.C1EAQ;
import X.C508580JqH;
import X.InterfaceC1033880ctz;
import X.InterfaceC1035380cwP;
import X.InterfaceC1038170d0u;
import X.InterfaceC1039680d3L;
import X.InterfaceC1039700d3N;
import X.InterfaceC1046730dEi;
import X.InterfaceC1051350dMA;
import android.view.View;
import android.widget.ImageView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.param.ImagePageConfig;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.experiment.CommentEvaluatePageBuildExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.monitor.Business;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentListOnImageAndAvatarClickListener implements InterfaceC1039700d3N, InterfaceC1033880ctz, InterfaceC1039680d3L {
    public final FragmentActivity a;
    public final Fragment b;
    public final InterfaceC1038170d0u c;
    public final InterfaceC1035380cwP d;
    public final InterfaceC1046730dEi e;
    public final LifecycleOwner f;
    public final C1043750d9u g;
    public final Lazy h;
    public CommentRoot<?> i;
    public VideoCommentPageParam j;
    public final Lazy k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public int f9023m;
    public final Lazy n;

    @Override // X.InterfaceC1039680d3L
    public final boolean LJIIJJI(User user, Comment comment, Map map) {
        return true;
    }

    public final String LJJIJ() {
        String eventType;
        VideoCommentPageParam videoCommentPageParamLJJIJIIJIL = LJJIJIIJIL();
        if (videoCommentPageParamLJJIJIIJIL == null || (eventType = videoCommentPageParamLJJIJIIJIL.getEventType()) == null) {
            return "";
        }
        return eventType;
    }

    public final String LJJIJIIJI() {
        VideoCommentPageParam videoCommentPageParamLJJIJIIJIL = LJJIJIIJIL();
        if (videoCommentPageParamLJJIJIIJIL != null) {
            return videoCommentPageParamLJJIJIIJIL.getGroupId();
        }
        return null;
    }

    public final VideoCommentPageParam LJJIJIIJIL() {
        VideoCommentPageParam videoCommentPageParam = this.j;
        if (videoCommentPageParam == null) {
            return this.g.b.getValue();
        }
        return videoCommentPageParam;
    }

    public final Integer LJJIIZI() {
        VideoCommentPageParam videoCommentPageParamLJJIJIIJIL;
        ImagePageConfig imagePageConfig;
        ImagePageConfig imagePageConfig2;
        if (C1065530dj2.LIZ() && (videoCommentPageParamLJJIJIIJIL = LJJIJIIJIL()) != null && (imagePageConfig = videoCommentPageParamLJJIJIIJIL.getImagePageConfig()) != null && imagePageConfig.getContainerId() != null) {
            VideoCommentPageParam videoCommentPageParamLJJIJIIJIL2 = LJJIJIIJIL();
            if (videoCommentPageParamLJJIJIIJIL2 == null || (imagePageConfig2 = videoCommentPageParamLJJIJIIJIL2.getImagePageConfig()) == null) {
                return null;
            }
            return imagePageConfig2.getContainerId();
        }
        if (this.a.findViewById(R.id.eaf) == null) {
            return null;
        }
        return Integer.valueOf(R.id.eaf);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.comment.model.Comment> LJJIIZ() {
        /*
            r4 = this;
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            boolean r0 = X.C1044770dBY.LIZ
            if (r0 == 0) goto L42
            X.0d92 r1 = X.InterfaceC1043310d9C.F2
            androidx.fragment.app.Fragment r0 = r4.b
            if (r0 != 0) goto L11
            androidx.fragment.app.FragmentActivity r0 = r4.a
        L11:
            r1.getClass()
            X.0d9C r0 = X.C1043210d92.LIZ(r0)
            if (r0 == 0) goto L4d
            java.util.List r0 = r0.im()
        L1e:
            if (r0 == 0) goto L4d
            java.util.Iterator r2 = r0.iterator()
        L24:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L4d
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.comment.api.ICommentItem r1 = (com.ss.android.ugc.aweme.comment.api.ICommentItem) r1
            boolean r0 = r1 instanceof X.InterfaceC1040120d43
            if (r0 == 0) goto L24
            X.0d43 r1 = (X.InterfaceC1040120d43) r1
            if (r1 == 0) goto L24
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r1.getComment()
            if (r0 == 0) goto L24
            r3.add(r0)
            goto L24
        L42:
            X.0d9u r0 = r4.g
            com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate r0 = r0.F
            if (r0 == 0) goto L4d
            java.util.List r0 = r0.LIZJ()
            goto L1e
        L4d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnImageAndAvatarClickListener.LJJIIZ():java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014c A[PHI: r4
      0x014c: PHI (r4v27 boolean) = (r4v25 boolean), (r4v28 boolean), (r4v28 boolean) binds: [B:79:0x0148, B:56:0x00dc, B:54:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014f  */
    @Override // X.InterfaceC1033880ctz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(android.view.View r31, com.ss.android.ugc.aweme.comment.model.Comment r32) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnImageAndAvatarClickListener.LJII(android.view.View, com.ss.android.ugc.aweme.comment.model.Comment):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x027d A[PHI: r17
      0x027d: PHI (r17v2 boolean) = (r17v1 boolean), (r17v4 boolean) binds: [B:129:0x0279, B:102:0x01e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01d9 A[PHI: r15
      0x01d9: PHI (r15v4 boolean) = (r15v2 boolean), (r15v5 boolean) binds: [B:92:0x01cf, B:95:0x01d7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL(final com.ss.android.ugc.aweme.comment.model.Comment r32, int r33, android.widget.ImageView r34) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnImageAndAvatarClickListener.LJJIJIL(com.ss.android.ugc.aweme.comment.model.Comment, int, android.widget.ImageView):void");
    }

    @Override // X.InterfaceC1039700d3N
    public final void LJJIII(View view, Comment comment, int i, ImageView imageView) {
        int size;
        Object feedPlayerContext;
        Boolean boolValueOf;
        FeedPlayerContext feedPlayerContext2;
        Aweme awemeLIZIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        if (comment == null) {
            return;
        }
        CommentVHHelper.LIZIZ(this.b);
        String strLJJIJIIJI = LJJIJIIJI();
        String eventType = LJJIJ();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        List<CommentImageStruct> imageList = comment.getImageList();
        boolean z = true;
        int iIntValue = 0;
        if (imageList != null && !imageList.isEmpty()) {
            if (!C1047160dFP.LIZ.isDuringPostingAndRetryOrToast(comment, this.a, new ALambdaS549S0200000_24(comment, this, 39))) {
                List<CommentImageStruct> imageList2 = comment.getImageList();
                if (imageList2 != null) {
                    size = imageList2.size();
                } else {
                    size = 0;
                }
                if (i < size) {
                    C1043750d9u c1043750d9u = this.g;
                    VideoCommentPageParam videoCommentPageParamLJJIJIIJIL = LJJIJIIJIL();
                    CommentImageStruct commentImageStruct = null;
                    InterfaceC1051350dMA commentTrackNode = null;
                    if (videoCommentPageParamLJJIJIIJIL != null) {
                        feedPlayerContext = videoCommentPageParamLJJIJIIJIL.getFeedPlayerContext();
                    } else {
                        feedPlayerContext = null;
                    }
                    if ((feedPlayerContext instanceof FeedPlayerContext) && (feedPlayerContext2 = (FeedPlayerContext) feedPlayerContext) != null) {
                        CommentRoot<?> commentRoot = this.i;
                        if (commentRoot != null) {
                            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                        } else {
                            awemeLIZIZ = null;
                        }
                        boolValueOf = Boolean.valueOf(feedPlayerContext2.LJIJJLI(awemeLIZIZ));
                    } else {
                        boolValueOf = null;
                    }
                    c1043750d9u.T = boolValueOf;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onImageClick");
                    sb.append(": isOriginPlaying=");
                    sb.append(this.g.T);
                    C1053000dOp.LJI(StringBuilderCache.release(sb));
                    this.g.U = System.currentTimeMillis();
                    Integer numValueOf = Integer.valueOf(i);
                    C1EAQ c1eaqLIZIZ = ActivityOptionsCompat.LIZIZ(R.anim.__res_0x7f010066, 0, this.a);
                    Intrinsics.checkNotNullExpressionValue(c1eaqLIZIZ, "makeCustomAnimation(...)");
                    CommentRoot<?> commentRoot2 = this.i;
                    if (commentRoot2 != null && !Intrinsics.areEqual(commentRoot2.LIZIZ, "8478") && ((CommentEvaluatePageBuildExp.LIZ() && Intrinsics.areEqual(commentRoot2.LIZIZ, "1201")) || Intrinsics.areEqual(commentRoot2.LIZIZ, "177") || C1052020dNF.LJIILJJIL(commentRoot2))) {
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        }
                        LJJIJIL(comment, iIntValue, imageView);
                        CommentRoot<?> commentRoot3 = this.i;
                        String strLJJIJ = LJJIJ();
                        VideoCommentPageParam videoCommentPageParamLJJIJIIJIL2 = LJJIJIIJIL();
                        if (videoCommentPageParamLJJIJIIJIL2 != null) {
                            commentTrackNode = videoCommentPageParamLJJIJIIJIL2.getCommentTrackNode();
                        }
                        C1048920dIF.LIZ(commentRoot3, strLJJIJ, comment, commentTrackNode);
                        return;
                    }
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.a, "//image_detail");
                    smartRouteBuildRoute.withParam("withZoomAnimation", true);
                    List<CommentImageStruct> imageList3 = comment.getImageList();
                    if (imageList3 != null) {
                        commentImageStruct = imageList3.get(0);
                    }
                    smartRouteBuildRoute.withParam("key_image", (Serializable) commentImageStruct);
                    smartRouteBuildRoute.withBundleAnimation(c1eaqLIZIZ.toBundle());
                    if (!((CommentOrientationViewModel) this.h.getValue()).dl1() && !((CommentOrientationViewModel) this.h.getValue()).e) {
                        z = false;
                    }
                    smartRouteBuildRoute.withParam("isLandscape", z);
                    smartRouteBuildRoute.open();
                    return;
                }
                return;
            }
            return;
        }
        C1052590dOA.LIZ(new C1052540dO5(Business.IMAGE_COMMENT, "imagelist_empty", "CommentListVHActionViewModel", "onImageClick"), true, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_id", strLJJIJIIJI), TuplesKt.to("enter_from", eventType)));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onImageClick");
        sb2.append(": comment.imageList.isNullOrEmpty()");
        C1053000dOp.LJFF(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0185  */
    @Override // X.InterfaceC1039680d3L
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJI(final com.ss.android.ugc.aweme.profile.model.User r36, final com.ss.android.ugc.aweme.comment.model.Comment r37, boolean r38, final java.lang.String r39) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1009
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnImageAndAvatarClickListener.LJIJI(com.ss.android.ugc.aweme.profile.model.User, com.ss.android.ugc.aweme.comment.model.Comment, boolean, java.lang.String):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommentListOnImageAndAvatarClickListener(FragmentActivity activity, Fragment fragment, CommentListDiggListener diggActionListener, C1046790dEo c1046790dEo, InterfaceC1046730dEi interfaceC1046730dEi) {
        FragmentActivity fragmentActivity;
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diggActionListener, "diggActionListener");
        this.a = activity;
        this.b = fragment;
        this.c = diggActionListener;
        this.d = c1046790dEo;
        this.e = interfaceC1046730dEi;
        if (fragment != 0) {
            fragmentActivity = fragment;
        } else {
            fragmentActivity = activity;
        }
        this.f = fragmentActivity;
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.g = c1043750d9uLIZIZ;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 392));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 391));
        this.f9023m = 1;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 390));
        c1043750d9uLIZIZ.a.observe(fragmentActivity, new C508580JqH(new ALambdaS908S0100000_24(this, 300)));
        c1043750d9uLIZIZ.b.observe(fragmentActivity, new C508580JqH(new ALambdaS908S0100000_24(this, 301)));
    }
}
