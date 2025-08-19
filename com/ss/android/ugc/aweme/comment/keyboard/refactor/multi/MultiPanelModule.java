package com.ss.android.ugc.aweme.comment.keyboard.refactor.multi;

import X.C1044620dBJ;
import X.C1048760dHz;
import X.C1049480dJ9;
import X.C1049500dJB;
import X.C1049570dJI;
import X.C1049600dJL;
import X.C1052230dNa;
import X.C1053220dPB;
import X.C1055690dTA;
import X.C1056400dUJ;
import X.InterfaceC1049390dJ0;
import X.InterfaceC1049520dJD;
import X.InterfaceC1049590dJK;
import X.InterfaceC1058690dY0;
import Y.ACListenerS61S0100000_24;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.util.CommentKeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes18.dex */
public final class MultiPanelModule extends BaseCmtInputModule<C1049480dJ9, C1049500dJB> implements InterfaceC1058690dY0 {

    /* renamed from: m, reason: collision with root package name */
    public FadeImageView f8993m;
    public LinearLayout n;
    public C1049570dJI o;
    public RecyclerView p;
    public List<InterfaceC1049590dJK> q;

    @Override // X.InterfaceC1058690dY0
    public final boolean AN() {
        C1049600dJL c1049600dJLMd;
        InterfaceC1049520dJD interfaceC1049520dJD = this.e.B;
        if (interfaceC1049520dJD == null || (c1049600dJLMd = interfaceC1049520dJD.md()) == null || !c1049600dJLMd.LIZ()) {
            return false;
        }
        return true;
    }

    public final void LJJIJ() {
        FadeImageView fadeImageView = this.f8993m;
        if (fadeImageView != null) {
            Drawable drawableMutate = fadeImageView.getDrawable().mutate();
            C1055690dTA c1055690dTA = this.e;
            DrawableCompat.setTint(drawableMutate, CommentColorUtil.LIZ(c1055690dTA.b, R.color.TextSecondary, c1055690dTA.g));
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        FadeImageView fadeImageViewGr;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        C1048760dHz c1048760dHz = InterfaceC1049390dJ0.LLZLL;
        C1055690dTA c1055690dTA = this.e;
        c1048760dHz.getClass();
        InterfaceC1049390dJ0 interfaceC1049390dJ0LIZ = C1048760dHz.LIZ(c1055690dTA);
        if (interfaceC1049390dJ0LIZ != null) {
            fadeImageViewGr = interfaceC1049390dJ0LIZ.gr();
        } else {
            fadeImageViewGr = null;
        }
        this.f8993m = fadeImageViewGr;
        if (fadeImageViewGr != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(fadeImageViewGr, new ACListenerS61S0100000_24(this, 56));
        }
        this.a.gl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.multi.MultiPanelModule$initView$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1049480dJ9) obj).LIZ;
            }
        }, new MultiPanelModule$initView$3(this, null));
        LJJIJ();
    }

    @Override // X.InterfaceC1058690dY0
    public final void updateVisibility(boolean z) {
        List<InterfaceC1049590dJK> listLIZJ;
        String uid;
        String str;
        String uid2;
        User userLIZIZ;
        String uid3;
        String str2;
        User userLIZIZ2;
        User userLIZIZ3;
        ViewGroup.LayoutParams layoutParams;
        C1049600dJL c1049600dJLMd;
        LinearLayout linearLayout;
        View view;
        List<InterfaceC1049590dJK> listLIZJ2;
        Context context;
        Context context2;
        C1049600dJL c1049600dJLMd2;
        if (NoDoubleClickUtils.LIZ(this.f8993m, 200L)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiPanel Container show:");
        sb.append(z);
        C1052230dNa.LIZJ(StringBuilderCache.release(sb));
        if (z) {
            if (!this.e.f) {
                FadeImageView fadeImageView = this.f8993m;
                if (fadeImageView != null) {
                    fadeImageView.setImageResource(R.drawable.__res_0x7f082e51);
                }
                FadeImageView fadeImageView2 = this.f8993m;
                if (fadeImageView2 != null) {
                    fadeImageView2.setRotation(45.0f);
                }
            } else {
                FadeImageView fadeImageView3 = this.f8993m;
                if (fadeImageView3 != null) {
                    fadeImageView3.setImageResource(R.drawable.__res_0x7f080846);
                }
            }
            FadeImageView fadeImageView4 = this.f8993m;
            if (fadeImageView4 != null) {
                fadeImageView4.setContentDescription(C1044620dBJ.LJJJJZ(R.string.__res_0x7f110172));
            }
            String str3 = null;
            if (this.n == null) {
                View view2 = this.d;
                if (view2 != null) {
                    linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.rny);
                } else {
                    linearLayout = null;
                }
                this.n = linearLayout;
                if (this.p == null && (view = this.d) != null && view.getContext() != null) {
                    InterfaceC1049520dJD interfaceC1049520dJD = this.e.B;
                    if (interfaceC1049520dJD != null && (c1049600dJLMd2 = interfaceC1049520dJD.md()) != null) {
                        listLIZJ2 = c1049600dJLMd2.LIZJ();
                    } else {
                        listLIZJ2 = null;
                    }
                    this.q = listLIZJ2;
                    View view3 = this.d;
                    if (view3 != null) {
                        context = view3.getContext();
                    } else {
                        context = null;
                    }
                    Intrinsics.checkNotNull(context);
                    RecyclerView recyclerView = new RecyclerView(context);
                    this.p = recyclerView;
                    View view4 = this.d;
                    if (view4 != null) {
                        context2 = view4.getContext();
                    } else {
                        context2 = null;
                    }
                    Intrinsics.checkNotNull(context2);
                    recyclerView.setLayoutManager(new GridLayoutManager(context2, 4));
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
                    int i = Constants.LJIIIZ;
                    layoutParams2.setMargins(i, Constants.LJIILIIL, i, 0);
                    List<InterfaceC1049590dJK> list = this.q;
                    C1055690dTA c1055690dTA = this.e;
                    C1049570dJI c1049570dJI = new C1049570dJI(list, c1055690dTA.B, c1055690dTA);
                    this.o = c1049570dJI;
                    RecyclerView recyclerView2 = this.p;
                    if (recyclerView2 != null) {
                        recyclerView2.setAdapter(c1049570dJI);
                    }
                    LinearLayout linearLayout2 = this.n;
                    if (linearLayout2 != null) {
                        linearLayout2.addView(this.p, layoutParams2);
                    }
                }
            }
            InterfaceC1049520dJD interfaceC1049520dJD2 = this.e.B;
            if (interfaceC1049520dJD2 != null && (c1049600dJLMd = interfaceC1049520dJD2.md()) != null) {
                listLIZJ = c1049600dJLMd.LIZJ();
            } else {
                listLIZJ = null;
            }
            this.q = listLIZJ;
            C1049570dJI c1049570dJI2 = this.o;
            if (c1049570dJI2 != null) {
                c1049570dJI2.a = listLIZJ;
                c1049570dJI2.notifyDataSetChanged();
            }
            LinearLayout linearLayout3 = this.n;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            int iLIZLLL = CommentKeyboardUtils.LIZLLL(false, false);
            if (iLIZLLL > 0) {
                LinearLayout linearLayout4 = this.n;
                if (linearLayout4 != null && (layoutParams = linearLayout4.getLayoutParams()) != null) {
                    layoutParams.height = iLIZLLL;
                }
                LinearLayout linearLayout5 = this.n;
                if (linearLayout5 != null) {
                    linearLayout5.requestLayout();
                }
            }
            C1055690dTA c1055690dTA2 = this.e;
            CommentRoot<?> commentRoot = c1055690dTA2.d;
            String str4 = c1055690dTA2.q;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str4);
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_cmt_plus_button");
            if (commentRoot != null && (userLIZIZ3 = commentRoot.LIZIZ()) != null) {
                uid = userLIZIZ3.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            if (commentRoot != null) {
                str = commentRoot.LIZ;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str);
            if (commentRoot != null) {
                commentRoot.LIZIZ();
            }
            eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C1053220dPB.LIZ(eventMapBuilderNewBuilder, c1055690dTA2, SupportedCmtTrackChainEvents.CMT_PLUS_BOARD_SHOW);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_plus_board_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobMultiPanelShow", "(Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/statistics/ICommentTrackNode;)V", ProfileManager.VERSION);
            List<InterfaceC1049590dJK> list2 = this.q;
            if (list2 != null) {
                for (InterfaceC1049590dJK interfaceC1049590dJK : list2) {
                    interfaceC1049590dJK.onShow();
                    C1055690dTA c1055690dTA3 = this.e;
                    CommentRoot<?> commentRoot2 = c1055690dTA3.d;
                    String str5 = c1055690dTA3.q;
                    String strLIZJ = interfaceC1049590dJK.LIZJ();
                    C1055690dTA c1055690dTA4 = this.e;
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("enter_from", str5);
                    eventMapBuilderNewBuilder2.appendParam("feature_name", strLIZJ);
                    if (commentRoot2 != null && (userLIZIZ2 = commentRoot2.LIZIZ()) != null) {
                        uid3 = userLIZIZ2.getUid();
                    } else {
                        uid3 = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("author_id", uid3);
                    if (commentRoot2 != null) {
                        str2 = commentRoot2.LIZ;
                    } else {
                        str2 = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("group_id", str2);
                    if (commentRoot2 != null) {
                        commentRoot2.LIZIZ();
                    }
                    eventMapBuilderNewBuilder2.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot2));
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder2);
                    C1053220dPB.LIZ(eventMapBuilderNewBuilder2, c1055690dTA4, SupportedCmtTrackChainEvents.CMT_PLUS_FEATURE_SHOW);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_plus_feature_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobMultiItemShow", "(Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/statistics/ICommentTrackNode;)V", ProfileManager.VERSION);
                }
            }
            C1055690dTA c1055690dTA5 = this.e;
            CommentRoot<?> commentRoot3 = c1055690dTA5.d;
            String str6 = c1055690dTA5.q;
            EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder3.appendParam("enter_from", str6);
            if (commentRoot3 != null && (userLIZIZ = commentRoot3.LIZIZ()) != null) {
                uid2 = userLIZIZ.getUid();
            } else {
                uid2 = null;
            }
            eventMapBuilderNewBuilder3.appendParam("author_id", uid2);
            if (commentRoot3 != null) {
                str3 = commentRoot3.LIZ;
            }
            eventMapBuilderNewBuilder3.appendParam("group_id", str3);
            if (commentRoot3 != null) {
                commentRoot3.LIZIZ();
            }
            eventMapBuilderNewBuilder3.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot3));
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder3);
            C1053220dPB.LIZ(eventMapBuilderNewBuilder3, c1055690dTA5, SupportedCmtTrackChainEvents.CMT_PLUS_BUTTON_CLICK);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_plus_button_click", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobMultiButtonClick", "(Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/statistics/ICommentTrackNode;)V", ProfileManager.VERSION);
        } else {
            LinearLayout linearLayout6 = this.n;
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(8);
            }
            if (!this.e.f) {
                FadeImageView fadeImageView5 = this.f8993m;
                if (fadeImageView5 != null) {
                    fadeImageView5.setImageResource(R.drawable.__res_0x7f082e51);
                }
                FadeImageView fadeImageView6 = this.f8993m;
                if (fadeImageView6 != null) {
                    fadeImageView6.setRotation(0.0f);
                }
            } else {
                FadeImageView fadeImageView7 = this.f8993m;
                if (fadeImageView7 != null) {
                    fadeImageView7.setImageResource(R.drawable.__res_0x7f080844);
                }
            }
            FadeImageView fadeImageView8 = this.f8993m;
            if (fadeImageView8 != null) {
                fadeImageView8.setContentDescription(C1044620dBJ.LJJJJZ(R.string.__res_0x7f110171));
            }
        }
        LJJIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiPanelModule(C1055690dTA inputContext, C1049500dJB viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1058690dY0.class, this, fragment);
        }
    }
}
