package com.ss.android.ugc.aweme.comment.adapter.vh.components;

import X.AbstractC1037950d0Y;
import X.C0BMF;
import X.C1037960d0Z;
import X.C1037980d0b;
import X.C1039460d2z;
import X.C1039670d3K;
import X.C1041280d5v;
import X.C1041300d5x;
import X.C1043750d9u;
import X.C1068710doA;
import X.C644350P9a;
import X.InterfaceC1039280d2h;
import X.InterfaceC961310b0w;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.aiclone.AiCloneFormatGuideDialog;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentFixShareComponentLeakSettings;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.commercialize.LegacyCommercializeServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS990S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VHSharedDataComponent extends AbstractC1037950d0Y {
    public static final List<Integer> LJIILJJIL = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{228, 229, 224, 304, 305});
    public static final List<Integer> LJIILL = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{225, 306});
    public static final List<Integer> LJIILLIIL = CollectionsKt__CollectionsJVMKt.listOf(1);
    public static final List<Integer> LJIIZILJ = CollectionsKt__CollectionsJVMKt.listOf(2);
    public static final List<Integer> LJIJ = CollectionsKt__CollectionsJVMKt.listOf(307);
    public final InterfaceC1039280d2h LJII;
    public final C644350P9a LJIIIIZZ;
    public CommentColorMode LJIIIZ;
    public C1043750d9u LJIIJ;
    public CommentOrientationViewModel LJIIJJI;
    public CmtModel LJIIL;
    public final Lazy LJIILIIL;

    /* JADX WARN: Multi-variable type inference failed */
    public VHSharedDataComponent() {
        this((InterfaceC1039280d2h) null, (C644350P9a) (0 == true ? 1 : 0), 7);
    }

    public final String LJJIFFI() {
        VideoCommentPageParam videoCommentPageParamLJJIIZI = LJJIIZI();
        if (videoCommentPageParamLJJIIZI != null) {
            return videoCommentPageParamLJJIIZI.getAuthorUid();
        }
        return null;
    }

    public final CommentListPanelConfig LJJII() {
        VideoCommentPageParam videoCommentPageParamLJJIIZI = LJJIIZI();
        if (videoCommentPageParamLJJIIZI != null) {
            return videoCommentPageParamLJJIIZI.getCommentListPanelConfig();
        }
        return null;
    }

    public final CommentRoot<?> LJJIII() {
        InterfaceC1039280d2h interfaceC1039280d2h = this.LJII;
        if (interfaceC1039280d2h != null) {
            return interfaceC1039280d2h.LJIIJJI();
        }
        return null;
    }

    public final String LJJIIJ() {
        VideoCommentPageParam videoCommentPageParamLJJIIZI = LJJIIZI();
        if (videoCommentPageParamLJJIIZI != null) {
            return videoCommentPageParamLJJIIZI.getCommentTag();
        }
        return null;
    }

    public final String LJJIIJZLJL() {
        VideoCommentPageParam videoCommentPageParamLJJIIZI = LJJIIZI();
        if (videoCommentPageParamLJJIIZI != null) {
            return videoCommentPageParamLJJIIZI.getGroupId();
        }
        return null;
    }

    public final boolean LJJIIZ() {
        VideoCommentPageParam videoCommentPageParamLJJIIZI = LJJIIZI();
        if (videoCommentPageParamLJJIIZI != null) {
            return videoCommentPageParamLJJIIZI.isLandscape();
        }
        return false;
    }

    public final VideoCommentPageParam LJJIIZI() {
        InterfaceC1039280d2h interfaceC1039280d2h = this.LJII;
        if (interfaceC1039280d2h != null) {
            return interfaceC1039280d2h.LIZ();
        }
        return null;
    }

    public final C1043750d9u LJJIJ() {
        Fragment fragment;
        FragmentActivity fragmentActivity;
        InterfaceC1039280d2h interfaceC1039280d2h = this.LJII;
        if (interfaceC1039280d2h != null) {
            fragment = interfaceC1039280d2h.getFragment();
        } else {
            fragment = null;
        }
        Context contextLJIIIZ = LJIIIZ();
        if (contextLJIIIZ instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) contextLJIIIZ;
        } else {
            fragmentActivity = null;
        }
        if (fragment != null && fragment.getActivity() != null) {
            return C1037980d0b.LIZ(fragment);
        }
        if (fragmentActivity == null) {
            return null;
        }
        return C1037980d0b.LIZIZ(fragmentActivity);
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    public final boolean LJJ(int i) {
        InterfaceC1039280d2h interfaceC1039280d2h = this.LJII;
        if (interfaceC1039280d2h == null) {
            return false;
        }
        return C1068710doA.LIZ(interfaceC1039280d2h.LJIIJJI(), this.LJII.LIZ(), i);
    }

    public final void LJJI(boolean z) {
        String str;
        String string;
        Aweme awemeLIZ = C1039460d2z.LIZ(LJJIIJZLJL());
        Context contextLJIIIZ = LJIIIZ();
        if (z) {
            str = UGCMonitor.TYPE_PHOTO;
        } else {
            str = "name";
        }
        LegacyCommercializeServiceImpl.LIZ().LJIIIIZZ(contextLJIIIZ, awemeLIZ, str);
        C1039460d2z.LIZIZ(awemeLIZ);
        Boolean boolLJII = LegacyCommercializeServiceImpl.LIZ().LJII(LJIIIZ(), awemeLIZ);
        Intrinsics.checkNotNullExpressionValue(boolLJII, "openFeedAdWebUrl(...)");
        if (!boolLJII.booleanValue()) {
            Context contextLJIIIZ2 = LJIIIZ();
            Context contextLJIIIZ3 = LJIIIZ();
            if (contextLJIIIZ3 != null) {
                string = contextLJIIIZ3.getString(R.string.__res_0x7f110287);
            } else {
                string = null;
            }
            DmtToast.makeNeutralToast(contextLJIIIZ2, string).show();
        }
    }

    public final void LJJIJL(Function2<? super RecyclerView.ViewHolder, ? super Integer, Unit> updateAction) {
        LifecycleOwner fragment;
        Comment comment;
        CommentItemViewState commentItemViewState;
        Intrinsics.checkNotNullParameter(updateAction, "updateAction");
        InterfaceC1039280d2h interfaceC1039280d2h = this.LJII;
        String cid = null;
        if (interfaceC1039280d2h == null || (fragment = interfaceC1039280d2h.getFragment()) == null) {
            Object objLJIIIZ = LJIIIZ();
            if (!(objLJIIIZ instanceof LifecycleOwner) || (fragment = (LifecycleOwner) objLJIIIZ) == null) {
                return;
            }
        }
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        C1043750d9u c1043750d9uLJJIJ = LJJIJ();
        if (c1043750d9uLJJIJ != null) {
            if (comment != null) {
                cid = comment.getCid();
            }
            c1043750d9uLJJIJ.Zk1(cid, new ALambdaS990S0100000_1(updateAction, (Function2<? super RecyclerView.ViewHolder, ? super Integer, Unit>) 1), fragment);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        CommentColorMode commentColorModeYk1;
        Lifecycle lifecycle;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        if (itemView.getContext() instanceof FragmentActivity) {
            Context context = itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ((FragmentActivity) context);
            if (commentColorViewModelLIZIZ == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
                commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
            }
            this.LJIIIZ = commentColorModeYk1;
            Context context2 = itemView.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.LJIIJJI = C1041300d5x.LIZ((FragmentActivity) context2);
            Context context3 = itemView.getContext();
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.LJIIJ = C1037980d0b.LIZIZ((FragmentActivity) context3);
            Activity activity = ViewUtils.getActivity(itemView);
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.LJIIL = C0BMF.LIZ((FragmentActivity) activity);
            InterfaceC1039280d2h interfaceC1039280d2h = this.LJII;
            if (interfaceC1039280d2h == null || (fragment = interfaceC1039280d2h.getFragment()) == null || (lifecycle = fragment.getLifecycle()) == null) {
                Context context4 = itemView.getContext();
                Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                lifecycle = ((ComponentActivity) context4).getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            }
            if (((Boolean) CommentFixShareComponentLeakSettings.LIZ.getValue()).booleanValue()) {
                final Context contextLJIIIZ = LJIIIZ();
                lifecycle.addObserver(new LifecycleEventObserver(contextLJIIIZ) { // from class: X.0B4D
                    public final WeakReference<Context> a;

                    {
                        Intrinsics.checkNotNullParameter(contextLJIIIZ, "context");
                        this.a = new WeakReference<>(contextLJIIIZ);
                    }

                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                        FragmentActivity fragmentActivity;
                        FragmentManager supportFragmentManager;
                        DialogFragment dialogFragment;
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (C277540AnV.LIZ[event.ordinal()] == 1) {
                            List<Integer> list = VHSharedDataComponent.LJIILJJIL;
                            Context context5 = this.a.get();
                            if ((context5 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context5) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                                AiCloneFormatGuideDialog.Companion.getClass();
                                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("jump_to_ai_clone_chat");
                                if ((fragmentFindFragmentByTag instanceof AiCloneFormatGuideDialog) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
                                    dialogFragment.dismiss();
                                }
                            }
                        }
                    }
                });
            } else {
                lifecycle.addObserver(new LifecycleEventObserver() { // from class: X.0B4E
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                        FragmentActivity fragmentActivity;
                        FragmentManager supportFragmentManager;
                        DialogFragment dialogFragment;
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (C277550AnW.LIZ[event.ordinal()] == 1) {
                            List<Integer> list = VHSharedDataComponent.LJIILJJIL;
                            Context contextLJIIIZ2 = this.a.LJIIIZ();
                            if ((contextLJIIIZ2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextLJIIIZ2) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                                AiCloneFormatGuideDialog.Companion.getClass();
                                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("jump_to_ai_clone_chat");
                                if ((fragmentFindFragmentByTag instanceof AiCloneFormatGuideDialog) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
                                    dialogFragment.dismiss();
                                }
                            }
                        }
                    }
                });
            }
        }
    }

    public /* synthetic */ VHSharedDataComponent(InterfaceC1039280d2h interfaceC1039280d2h, C644350P9a c644350P9a, int i) {
        this((i & 1) != 0 ? null : interfaceC1039280d2h, (i & 2) != 0 ? null : c644350P9a, (i & 4) != 0 ? CommentColorMode.MODE_LIGHT : null);
    }

    public VHSharedDataComponent(InterfaceC1039280d2h interfaceC1039280d2h, C644350P9a c644350P9a, CommentColorMode colorMode) {
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        this.LJII = interfaceC1039280d2h;
        this.LJIIIIZZ = c644350P9a;
        this.LJIIIZ = colorMode;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(67));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJI(final android.view.View r20, final com.ss.android.ugc.aweme.comment.model.Comment r21, final X.C1039440d2x r22) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent.LJJIJIIJI(android.view.View, com.ss.android.ugc.aweme.comment.model.Comment, X.0d2x):void");
    }

    public final boolean LJJIJIIJIL(View view, Comment comment, int i, String enterMethod, boolean z, boolean z2) {
        String uid;
        User user;
        User user2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (NoDoubleClickUtils.isDoubleClick(view) || LJJ(i)) {
            return false;
        }
        if (comment != null && (user2 = comment.getUser()) != null) {
            uid = user2.getUid();
        } else {
            uid = null;
        }
        if (!StringUtilsKt.isNonNullOrEmpty(uid)) {
            return false;
        }
        if (z2 && comment != null && (user = comment.getUser()) != null && user.isAdFake()) {
            LJJI(z);
            return true;
        }
        return C1039670d3K.LIZLLL(this.LJIIIIZZ, comment, z, enterMethod);
    }
}
