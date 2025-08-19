package com.ss.android.ugc.aweme.dsp.playlist.batchmanagement;

import X.AbstractC2191021AiH;
import X.C1098904Bk;
import X.C1363370lTQ;
import X.C2189431Afi;
import X.C2190621Ahd;
import X.C2190641Ahf;
import X.C2190651Ahg;
import X.C2190831Ahy;
import X.C2190931Ai8;
import X.C2194581Ao1;
import X.C508970Jqu;
import X.InterfaceC2190951AiA;
import X.InterfaceC2190961AiB;
import X.InterfaceC2190991AiE;
import Y.AActionS604S0100000_46;
import Y.ACListenerS264S0200000_46;
import Y.ACListenerS565S0100000_46;
import Y.AConsumerS133S0100000_46;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.titlebar.DuxTextTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.arch.page.Page;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.playlist.base.MusicLoadingDialog;
import com.ss.android.ugc.aweme.dsp.playlist.batchmanagement.MusicPlaylistBatchManagementFragment;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistSongChangeDispatcher;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS106S0110000_40;
import kotlin.jvm.internal.ALambdaS111S0110000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class MusicPlaylistBatchManagementFragment extends MDBaseFragment implements InterfaceC2190961AiB, InterfaceC2190991AiE, InterfaceC2190951AiA {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f9607t = 0;
    public final ItemTouchHelper n;
    public C2190831Ahy o;
    public DuxTextTitleBar p;
    public DmtTextView q;
    public DmtTextView r;
    public MusicLoadingDialog s;

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/playlist/batchmanagement/MusicPlaylistBatchManagementFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MusicPlaylistBatchManagementFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final int layoutId() {
        return R.layout.__res_0x7f0d2412;
    }

    @Override // X.InterfaceC2190991AiE
    public final void YQ() {
        C2190831Ahy c2190831Ahy = this.o;
        if (c2190831Ahy != null) {
            c2190831Ahy.y = null;
        }
    }

    public final C2190621Ahd HV() {
        C1363370lTQ c1363370lTQ = this.f;
        if (c1363370lTQ instanceof C2190621Ahd) {
            return (C2190621Ahd) c1363370lTQ;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicPlaylistBatchManagementFragment() {
        super(new Page(null, MiniLunaPage.PLAYLIST_MANAGE_SONG, null));
        MiniLunaPage.Companion.getClass();
        this.n = new ItemTouchHelper(new AbstractC2191021AiH() { // from class: X.1AiG
            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean isItemViewSwipeEnabled() {
                return false;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean isLongPressDragEnabled() {
                return false;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                return ItemTouchHelper.Callback.makeMovementFlags(3, 0);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean canDropOver(RecyclerView recyclerView, RecyclerView.ViewHolder current, RecyclerView.ViewHolder target) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(current, "current");
                Intrinsics.checkNotNullParameter(target, "target");
                if (current.getItemViewType() == target.getItemViewType() && (target instanceof InterfaceC2191031AiI)) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final int interpolateOutOfBoundsScroll(RecyclerView recyclerView, int i, int i2, int i3, long j) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                return RangesKt___RangesKt.coerceIn(super.interpolateOutOfBoundsScroll(recyclerView, i, i2, i3, j) * 5, -40, 40);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onChildDraw(Canvas c, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
                RecyclerViewWithFooterAdapter recyclerViewWithFooterAdapter;
                int basicItemCount;
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter instanceof C2190831Ahy) {
                    recyclerViewWithFooterAdapter = (RecyclerViewWithFooterAdapter) adapter;
                } else {
                    recyclerViewWithFooterAdapter = null;
                }
                if (recyclerViewWithFooterAdapter != null) {
                    basicItemCount = recyclerViewWithFooterAdapter.getBasicItemCount() * viewHolder.itemView.getHeight();
                } else {
                    basicItemCount = 0;
                }
                if (basicItemCount < recyclerView.getHeight()) {
                    float top = viewHolder.itemView.getTop() + f2;
                    float f3 = 0 - top;
                    float bottom = (viewHolder.itemView.getBottom() + f2) - basicItemCount;
                    if (f3 > 0.0f) {
                        f2 += f3;
                    } else if (bottom > 0.0f) {
                        f2 -= bottom;
                    }
                    super.onChildDraw(c, recyclerView, viewHolder, f, f2, i, z);
                    return;
                }
                if (recyclerView.canScrollVertically(-1) && recyclerView.canScrollVertically(1)) {
                    super.onChildDraw(c, recyclerView, viewHolder, f, f2, i, z);
                    return;
                }
                int height = recyclerView.getHeight();
                float top2 = viewHolder.itemView.getTop() + f2;
                float f4 = 0 - top2;
                float bottom2 = (viewHolder.itemView.getBottom() + f2) - height;
                if (f4 > 0.0f) {
                    f2 += f4;
                } else if (bottom2 > 0.0f) {
                    f2 -= bottom2;
                }
                super.onChildDraw(c, recyclerView, viewHolder, f, f2, i, z);
            }
        });
    }

    @Override // X.InterfaceC2190951AiA
    public final boolean p7() {
        C2190621Ahd c2190621AhdHV;
        Integer num;
        C2190621Ahd c2190621AhdHV2 = HV();
        if (c2190621AhdHV2 != null && c2190621AhdHV2.e && (c2190621AhdHV = HV()) != null && (num = c2190621AhdHV.d) != null && (num.intValue() == 4 || num.intValue() == 7)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void observeLiveData() {
        C2190621Ahd c2190621Ahd;
        C1363370lTQ c1363370lTQ = this.f;
        if ((c1363370lTQ instanceof C2190621Ahd) && (c2190621Ahd = (C2190621Ahd) c1363370lTQ) != null) {
            C508970Jqu.LIZ(this, c2190621Ahd.g, new ALambdaS930S0100000_46(this, 279));
            C508970Jqu.LIZ(this, c2190621Ahd.f4584m, new ALambdaS930S0100000_46(this, 280));
            C508970Jqu.LIZ(this, c2190621Ahd.k, new ALambdaS930S0100000_46(this, 281));
            C508970Jqu.LIZ(this, c2190621Ahd.n, new ALambdaS930S0100000_46(this, 282));
            C508970Jqu.LIZ(this, c2190621Ahd.i, new ALambdaS930S0100000_46(this, 283));
            C508970Jqu.LIZ(this, c2190621Ahd.s, new ALambdaS518S0200000_46(c2190621Ahd, this, 70));
            C508970Jqu.LIZ(this, c2190621Ahd.o, new ALambdaS518S0200000_46(this, c2190621Ahd, 71));
            C508970Jqu.LIZ(this, c2190621Ahd.l, new ALambdaS890S0100000_6(this, 679));
            C508970Jqu.LIZ(this, c2190621Ahd.j, new ALambdaS930S0100000_46(this, 284));
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final C1363370lTQ uV() {
        Integer numValueOf;
        String string;
        ViewModel viewModel = ViewModelProviders.of(this).get((Class<ViewModel>) C2190621Ahd.class);
        C2190621Ahd c2190621Ahd = (C2190621Ahd) viewModel;
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("EXTRA_KEY_PLAYLIST_ID", "")) != null) {
            str = string;
        }
        c2190621Ahd.getClass();
        c2190621Ahd.c = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            numValueOf = Integer.valueOf(arguments2.getInt("EXTRA_KEY_PLAYLIST_CATEGORY", 0));
        } else {
            numValueOf = null;
        }
        c2190621Ahd.d = numValueOf;
        c2190621Ahd.e = this.k;
        c2190621Ahd.b = this.e;
        return (C1363370lTQ) viewModel;
    }

    @Override // X.InterfaceC2190961AiB
    public final void LLLLLLZZ(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder != null) {
            this.n.startDrag(viewHolder);
            C2190831Ahy c2190831Ahy = this.o;
            if (c2190831Ahy != null) {
                c2190831Ahy.y = viewHolder;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.addCallback(this, new OnBackPressedCallback() { // from class: X.1Ai2
                @Override // androidx.activity.OnBackPressedCallback
                public final void handleOnBackPressed() {
                    boolean z;
                    C2190621Ahd c2190621Ahd;
                    List<C2190651Ahg> listYk1;
                    MusicPlaylistBatchManagementFragment musicPlaylistBatchManagementFragment = this.LIZ;
                    C2190831Ahy c2190831Ahy = musicPlaylistBatchManagementFragment.o;
                    if (c2190831Ahy != null) {
                        z = c2190831Ahy.B;
                    } else {
                        z = false;
                    }
                    if (z) {
                        C1363370lTQ c1363370lTQ = musicPlaylistBatchManagementFragment.f;
                        if ((c1363370lTQ instanceof C2190621Ahd) && (c2190621Ahd = (C2190621Ahd) c1363370lTQ) != null && (listYk1 = c2190621Ahd.Yk1()) != null && !listYk1.isEmpty()) {
                            Context context = this.LIZ.getContext();
                            if (context != null) {
                                MusicPlaylistBatchManagementFragment musicPlaylistBatchManagementFragment2 = this.LIZ;
                                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                                duxAlertDialogBuilder.title("调整歌曲顺序");
                                duxAlertDialogBuilder.message("是否保留调整后的歌曲顺序？");
                                DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "放弃", new ACListenerS264S0200000_46(this, musicPlaylistBatchManagementFragment2, 2), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                                DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "保留", new ACListenerS264S0200000_46(musicPlaylistBatchManagementFragment2, listYk1, 3), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                                duxAlertDialogBuilder.cancelable(false);
                                duxAlertDialogBuilder.show();
                            }
                        } else {
                            setEnabled(false);
                            FragmentActivity activity2 = this.LIZ.getActivity();
                            if (activity2 != null) {
                                activity2.onBackPressed();
                            }
                        }
                    } else {
                        setEnabled(false);
                        FragmentActivity activity3 = this.LIZ.getActivity();
                        if (activity3 != null) {
                            activity3.onBackPressed();
                        }
                    }
                    try {
                        C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.bat12.MusicPlaylistBatchManagementFragment$onCreate$1", "com_ss_android_ugc_aweme_dsp_playlist_batchmanagement_MusicPlaylistBatchManagementFragment$onCreate$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                {
                    super(true);
                }
            });
        }
    }

    public final void IV(final boolean z) {
        float f;
        DmtTextView dmtTextView = this.q;
        float f2 = 1.0f;
        if (dmtTextView != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.34f;
            }
            dmtTextView.setAlpha(f);
        }
        DmtTextView dmtTextView2 = this.q;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new DebounceOnClickListener() { // from class: X.1Aha
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:32:0x007a  */
                /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void doClick(android.view.View r13) {
                    /*
                        r12 = this;
                        boolean r0 = r1
                        if (r0 == 0) goto L80
                        com.ss.android.ugc.aweme.dsp.playlist.batchmanagement.MusicPlaylistBatchManagementFragment r0 = r2
                        android.content.Context r3 = r0.getContext()
                        if (r3 == 0) goto L79
                        com.ss.android.ugc.aweme.dsp.playlist.batchmanagement.MusicPlaylistBatchManagementFragment r2 = r2
                        X.1Ahd r0 = r2.HV()
                        if (r0 == 0) goto L3b
                        java.util.List r1 = r0.Zk1()
                        java.util.ArrayList r4 = new java.util.ArrayList
                        r0 = 10
                        int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
                        r4.<init>(r0)
                        java.util.ArrayList r1 = (java.util.ArrayList) r1
                        java.util.Iterator r1 = r1.iterator()
                    L29:
                        boolean r0 = r1.hasNext()
                        if (r0 == 0) goto L3f
                        java.lang.Object r0 = r1.next()
                        X.1Ahf r0 = (X.C2190641Ahf) r0
                        X.1Anv r0 = r0.LIZIZ
                        r4.add(r0)
                        goto L29
                    L3b:
                        java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
                    L3f:
                        r5 = 0
                        java.lang.String r6 = "playlist_manage"
                        com.ss.android.ugc.aweme.player.player.PageContext r0 = r2.e
                        r9 = 0
                        if (r0 == 0) goto L7e
                        com.ss.android.ugc.aweme.external.MobParam r0 = r0.c
                        if (r0 == 0) goto L7e
                        java.lang.String r7 = r0.getQueueName()
                    L4f:
                        X.1Ahd r0 = r2.HV()
                        if (r0 == 0) goto L7c
                        java.lang.String r8 = r0.c
                    L57:
                        X.0lTQ r1 = r2.f
                        boolean r0 = r1 instanceof X.C2190621Ahd
                        if (r0 == 0) goto L69
                        X.1Ahd r1 = (X.C2190621Ahd) r1
                        if (r1 == 0) goto L69
                        boolean r0 = r1.al1()
                        java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
                    L69:
                        X.1Ahd r0 = r2.HV()
                        if (r0 == 0) goto L7a
                        boolean r0 = r0.e
                        r10 = 1
                        if (r0 != r10) goto L7a
                    L74:
                        com.ss.android.ugc.aweme.player.player.PageContext r11 = r2.e
                        X.C2190491AhQ.LIZ(r3, r4, r5, r6, r7, r8, r9, r10, r11)
                    L79:
                        return
                    L7a:
                        r10 = 0
                        goto L74
                    L7c:
                        r8 = r5
                        goto L57
                    L7e:
                        r7 = r5
                        goto L4f
                    L80:
                        com.ss.android.ugc.aweme.dsp.playlist.batchmanagement.MusicPlaylistBatchManagementFragment r0 = r2
                        android.content.Context r1 = r0.getContext()
                        r0 = 2131842783(0x7f1156df, float:1.9318912E38)
                        com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
                        r0.show()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2190591Aha.doClick(android.view.View):void");
                }
            });
        }
        DmtTextView dmtTextView3 = this.r;
        if (dmtTextView3 != null) {
            if (!z) {
                f2 = 0.34f;
            }
            dmtTextView3.setAlpha(f2);
        }
        DmtTextView dmtTextView4 = this.r;
        if (dmtTextView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, new DebounceOnClickListener() { // from class: X.1Ai0
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    String string;
                    int size;
                    String string2;
                    String string3;
                    Set<String> set;
                    if (z) {
                        Context context = this.getContext();
                        if (context != null) {
                            MusicPlaylistBatchManagementFragment musicPlaylistBatchManagementFragment = this;
                            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                            Context context2 = musicPlaylistBatchManagementFragment.getContext();
                            if (context2 != null) {
                                string = context2.getString(R.string.__res_0x7f1156f4);
                            } else {
                                string = null;
                            }
                            duxAlertDialogBuilder.title(string);
                            String string4 = musicPlaylistBatchManagementFragment.getString(R.string.__res_0x7f1156f5);
                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                            Object[] objArr = new Object[1];
                            C2190621Ahd c2190621AhdHV = musicPlaylistBatchManagementFragment.HV();
                            if (c2190621AhdHV != null && (set = c2190621AhdHV.p) != null) {
                                size = set.size();
                            } else {
                                size = 0;
                            }
                            objArr[0] = Integer.valueOf(size);
                            String str = String.format(string4, Arrays.copyOf(objArr, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            duxAlertDialogBuilder.message(str);
                            Context context3 = musicPlaylistBatchManagementFragment.getContext();
                            String str2 = "";
                            if (context3 == null || (string2 = context3.getString(R.string.__res_0x7f1156e6)) == null) {
                                string2 = "";
                            }
                            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, string2, new DialogInterface.OnClickListener() { // from class: X.1Ai9
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    dialogInterface.dismiss();
                                }
                            }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                            Context context4 = musicPlaylistBatchManagementFragment.getContext();
                            if (context4 != null && (string3 = context4.getString(R.string.__res_0x7f1156f3)) != null) {
                                str2 = string3;
                            }
                            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, str2, new ACListenerS565S0100000_46(musicPlaylistBatchManagementFragment, 2), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                            duxAlertDialogBuilder.cancelable(false);
                            duxAlertDialogBuilder.show();
                            return;
                        }
                        return;
                    }
                    DmtToast.makeNeutralToast(this.getContext(), R.string.__res_0x7f1156e1).show();
                }
            });
        }
    }

    @Override // X.InterfaceC2190951AiA
    public final void l4(C2190641Ahf track) {
        C2190621Ahd c2190621Ahd;
        Intrinsics.checkNotNullParameter(track, "track");
        C1363370lTQ c1363370lTQ = this.f;
        if ((c1363370lTQ instanceof C2190621Ahd) && (c2190621Ahd = (C2190621Ahd) c1363370lTQ) != null) {
            C2190651Ahg c2190651Ahg = track.LIZ;
            boolean z = !c2190651Ahg.LIZLLL;
            c2190651Ahg.LIZLLL = z;
            if (z) {
                c2190621Ahd.p.add(track.LIZIZ.getId());
            } else {
                c2190621Ahd.p.remove(track.LIZIZ.getId());
            }
            c2190621Ahd.n.postValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void initView(View view) {
        ConstraintLayout.LayoutParams layoutParams;
        int dimension;
        Resources resources;
        C2190621Ahd c2190621Ahd;
        ConstraintLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(view, "view");
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wq7);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.n.attachToRecyclerView(recyclerView);
        C2190831Ahy c2190831Ahy = new C2190831Ahy();
        c2190831Ahy.x = this;
        c2190831Ahy.z = this;
        c2190831Ahy.A = this;
        this.o = c2190831Ahy;
        recyclerView.setAdapter(c2190831Ahy);
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setChangeDuration(0L);
        defaultItemAnimator.setMoveDuration(25L);
        recyclerView.setItemAnimator(defaultItemAnimator);
        DuxTextTitleBar duxTextTitleBar = (DuxTextTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bqz);
        this.p = duxTextTitleBar;
        if (duxTextTitleBar != null) {
            duxTextTitleBar.setOnTitleBarClickListener(new C2190931Ai8(this));
        }
        DuxTextTitleBar duxTextTitleBar2 = this.p;
        if (duxTextTitleBar2 != null) {
            duxTextTitleBar2.LIZLLL(false);
        }
        ViewCompat.setTranslationZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bq1), 20.0f);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bqx);
        if (dmtTextView != null) {
            Drawable drawable = ResourcesCompat.getDrawable(dmtTextView.getContext().getResources(), R.drawable.__res_0x7f0844f6, dmtTextView.getContext().getTheme());
            if (drawable != null) {
                drawable.setBounds(0, 0, C1098904Bk.LIZIZ(18), C1098904Bk.LIZIZ(18));
                dmtTextView.setCompoundDrawables(null, drawable, null, null);
            }
            ViewCompat.setTranslationZ(dmtTextView, 20.0f);
        } else {
            dmtTextView = null;
        }
        this.q = dmtTextView;
        DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bqy);
        if (dmtTextView2 != null) {
            Drawable drawable2 = ResourcesCompat.getDrawable(dmtTextView2.getContext().getResources(), R.drawable.__res_0x7f0844f7, dmtTextView2.getContext().getTheme());
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, C1098904Bk.LIZIZ(16), C1098904Bk.LIZIZ(16));
                dmtTextView2.setCompoundDrawables(null, drawable2, null, null);
            }
            ViewCompat.setTranslationZ(dmtTextView2, 20.0f);
        } else {
            dmtTextView2 = null;
        }
        this.r = dmtTextView2;
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("EXTRA_KEY_FROM_PUBLISHER")) {
            DmtTextView dmtTextView3 = this.q;
            if (dmtTextView3 != null) {
                dmtTextView3.setVisibility(8);
            }
            DmtTextView dmtTextView4 = this.r;
            if (dmtTextView4 != null) {
                ViewGroup.LayoutParams layoutParams3 = dmtTextView4.getLayoutParams();
                if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams3) != null) {
                    layoutParams2.leftToLeft = 0;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = 0;
                } else {
                    layoutParams2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView4, layoutParams2);
            }
        } else {
            DmtTextView dmtTextView5 = this.q;
            if (dmtTextView5 != null) {
                dmtTextView5.setVisibility(0);
            }
            DmtTextView dmtTextView6 = this.r;
            if (dmtTextView6 != null) {
                ViewGroup.LayoutParams layoutParams4 = dmtTextView6.getLayoutParams();
                if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
                    layoutParams.leftToLeft = -1;
                    Context context = getContext();
                    if (context != null && (resources = context.getResources()) != null) {
                        dimension = (int) resources.getDimension(R.dimen.__res_0x7f070762);
                    } else {
                        dimension = 0;
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = dimension;
                } else {
                    layoutParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView6, layoutParams);
            }
        }
        IV(false);
        Context context2 = getContext();
        if (context2 != null) {
            this.s = new MusicLoadingDialog(context2, R.style.__res_0x7f1204c3, R.string.__res_0x7f1160a1);
        }
        C1363370lTQ c1363370lTQ = this.f;
        if ((c1363370lTQ instanceof C2190621Ahd) && (c2190621Ahd = (C2190621Ahd) c1363370lTQ) != null) {
            c2190621Ahd.bl1();
        }
    }

    public final Boolean GV(List<C2190651Ahg> list, boolean z) {
        C2190621Ahd c2190621Ahd;
        C2190831Ahy c2190831Ahy = this.o;
        boolean z2 = false;
        if (c2190831Ahy != null) {
            c2190831Ahy.B = false;
        }
        C1363370lTQ c1363370lTQ = this.f;
        if (!(c1363370lTQ instanceof C2190621Ahd) || (c2190621Ahd = (C2190621Ahd) c1363370lTQ) == null) {
            return null;
        }
        if (list == null) {
            list = c2190621Ahd.Yk1();
        }
        if (!list.isEmpty()) {
            if (!z) {
                c2190621Ahd.r = list;
            }
            if (Intrinsics.areEqual(c2190621Ahd.c, "kTempMusicPlaylistID")) {
                c2190621Ahd.i.postValue(Boolean.TRUE);
                c2190621Ahd.s.postValue(1);
                List<? extends C2194581Ao1> list2 = MusicPlaylistSongChangeDispatcher.LIZ;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C2190651Ahg) it.next()).LIZJ);
                }
                MusicPlaylistSongChangeDispatcher.LIZ(arrayList);
                c2190621Ahd.i.postValue(Boolean.FALSE);
            } else {
                Disposable disposableSubscribe = DspRepository.LJIIL(c2190621Ahd.c, list, c2190621Ahd.e).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(c2190621Ahd, 288), 52)).doFinally(new AActionS604S0100000_46(c2190621Ahd, 9)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS111S0110000_46(c2190621Ahd, z, 9), 52), new AConsumerS133S0100000_46((Function1) new ALambdaS106S0110000_40(c2190621Ahd, z, 0), 52));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C2189431Afi.LIZ(disposableSubscribe, c2190621Ahd);
            }
            z2 = true;
        }
        return Boolean.valueOf(z2);
    }
}
