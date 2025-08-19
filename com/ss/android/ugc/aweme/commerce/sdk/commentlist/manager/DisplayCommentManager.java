package com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager;

import X.AbstractC1051800dMt;
import X.C03B7;
import X.C1035290cwG;
import X.C1044620dBJ;
import X.C1046450dEG;
import X.C1046540dEP;
import X.C1050530dKq;
import X.C1050820dLJ;
import X.C1051640dMd;
import X.C1051670dMg;
import X.C1051700dMj;
import X.C1051720dMl;
import X.C1051780dMr;
import X.C1054560dRL;
import X.C1054690dRY;
import X.C1060860dbV;
import X.C1060870dbW;
import X.C10W6;
import X.C1680806bL;
import X.C2025607pr;
import X.C2025707ps;
import X.C644350P9a;
import X.InterfaceC1036670cyU;
import X.InterfaceC1038170d0u;
import X.InterfaceC1039690d3M;
import X.InterfaceC1039700d3N;
import X.InterfaceC1039720d3P;
import X.InterfaceC1039750d3S;
import X.InterfaceC1039770d3U;
import X.InterfaceC1042380d7h;
import X.InterfaceC1050680dL5;
import X.InterfaceC1051330dM8;
import X.InterfaceC1051350dMA;
import X.InterfaceC1051710dMk;
import X.InterfaceC1051880dN1;
import android.app.Activity;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CompatConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.FastEmojiConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.ImagesPreviewConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.InputAreaConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.RichEditorConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.WordCountConfig;
import com.ss.android.ugc.aweme.comment.list.ICommentPostingManager;
import com.ss.android.ugc.aweme.comment.model.BaseCommentResponse;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.model.ReportCommentParam;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.IDisableCommentStrategy;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.adapter.CommentListAdapter;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.DisplayCommentManager;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.PostCommentManager;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.bravo.InputControllerBravo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentEvaluatePageBuildExp;
import com.ss.android.ugc.aweme.experiment.CommentMultiImageCountSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes18.dex */
public final class DisplayCommentManager {
    public final Fragment LIZ;
    public final C1046450dEG LIZIZ;
    public PostCommentManager LIZJ;
    public final C644350P9a LIZLLL = new C644350P9a(CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1039690d3M() { // from class: X.0dMo
        @Override // X.InterfaceC1039690d3M
        public final void LJJIFFI(Comment comment, CommentMobParameters commentMobParameters, View view) {
        }

        @Override // X.InterfaceC1039690d3M
        public final void LJJI(Comment comment, CommentMobParameters commentMobParameters) {
            Long groupId;
            DisplayCommentManager displayCommentManager = this.a;
            PostCommentManager postCommentManager = displayCommentManager.LIZJ;
            if (postCommentManager != null) {
                if (comment != null) {
                    groupId = comment.getGroupId();
                } else {
                    groupId = null;
                }
                postCommentManager.d = groupId;
            }
            PostCommentManager postCommentManager2 = displayCommentManager.LIZJ;
            if (postCommentManager2 != null) {
                postCommentManager2.LJI(comment, commentMobParameters, "click_review_comment");
            }
        }
    }, new InterfaceC1039720d3P() { // from class: X.0dMi
        @Override // X.InterfaceC1039720d3P
        public final void LJIJJ(Comment comment, CommentMobParameters commentMobParameters) {
            Aweme aweme;
            Long l;
            Long l2;
            DisplayCommentManager displayCommentManager = this.a;
            displayCommentManager.getClass();
            C1046450dEG c1046450dEG = displayCommentManager.LIZIZ;
            Long groupId = null;
            if (c1046450dEG != null) {
                aweme = c1046450dEG.c;
            } else {
                aweme = null;
            }
            PostCommentManager postCommentManager = displayCommentManager.LIZJ;
            if (postCommentManager != null) {
                l = postCommentManager.e;
            } else {
                l = null;
            }
            String strValueOf = String.valueOf(l);
            PostCommentManager postCommentManager2 = displayCommentManager.LIZJ;
            if (postCommentManager2 != null) {
                l2 = postCommentManager2.d;
            } else {
                l2 = null;
            }
            C1051670dMg.LIZ(new C1051700dMj(comment, aweme, "click_reply_icon", strValueOf, String.valueOf(l2)));
            PostCommentManager postCommentManager3 = displayCommentManager.LIZJ;
            if (postCommentManager3 != null) {
                if (comment != null) {
                    groupId = comment.getGroupId();
                }
                postCommentManager3.d = groupId;
            }
            PostCommentManager postCommentManager4 = displayCommentManager.LIZJ;
            if (postCommentManager4 != null) {
                postCommentManager4.LJI(comment, commentMobParameters, "click_review_comment");
            }
        }
    }, new InterfaceC1038170d0u() { // from class: X.0dKj
        @Override // X.InterfaceC1038170d0u
        public final void LJIL(C1040310d4M c1040310d4M) {
        }

        @Override // X.InterfaceC1038170d0u
        public final void LIZLLL(final Comment comment, int i, C1040310d4M c1040310d4M) {
            FragmentActivity activity;
            Object objFindViewHolderForLayoutPosition;
            final InterfaceC1041550d6M interfaceC1041550d6M;
            CommentListAdapter commentListAdapter;
            RecyclerView recyclerView;
            final DisplayCommentManager displayCommentManager = this.a;
            displayCommentManager.getClass();
            if (comment != null) {
                final boolean z = true;
                if (comment.getUserDigged() == 1) {
                    z = false;
                }
                Fragment fragment = displayCommentManager.LIZ;
                if (fragment != null && (activity = fragment.getActivity()) != null) {
                    C1046450dEG c1046450dEG = displayCommentManager.LIZIZ;
                    String enterFrom = null;
                    if (c1046450dEG != null && (commentListAdapter = c1046450dEG.d) != null && (recyclerView = commentListAdapter.c) != null) {
                        objFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(i);
                    } else {
                        objFindViewHolderForLayoutPosition = null;
                    }
                    if (objFindViewHolderForLayoutPosition instanceof InterfaceC1041550d6M) {
                        interfaceC1041550d6M = (InterfaceC1041550d6M) objFindViewHolderForLayoutPosition;
                    } else {
                        interfaceC1041550d6M = null;
                    }
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    C1041440d6B c1041440d6B = new C1041440d6B();
                    c1041440d6B.LIZLLL = comment.getAwemeId();
                    c1041440d6B.LIZIZ = comment.getCid();
                    C1046450dEG c1046450dEG2 = displayCommentManager.LIZIZ;
                    if (c1046450dEG2 != null) {
                        enterFrom = c1046450dEG2.getEnterFrom();
                    }
                    c1041440d6B.LIZ = enterFrom;
                    c1041440d6B.LJIIJ = String.valueOf(comment.getGroupId());
                    c1041440d6B.LJIIJJI = "1201";
                    c1041440d6B.LJIIL = ProfileManager.VERSION;
                    commentServiceLLLL.LJJJLL(activity, z, new C1050350dKY(c1041440d6B), new InterfaceC1052390dNq() { // from class: X.0dKk
                        @Override // X.InterfaceC1052390dNq
                        public final void LIZJ() {
                            String enterFrom2;
                            InterfaceC1041550d6M interfaceC1041550d6M2 = interfaceC1041550d6M;
                            if (interfaceC1041550d6M2 != null) {
                                interfaceC1041550d6M2.LJJIIJ();
                            }
                            if (z) {
                                displayCommentManager.LIZJ(comment);
                                return;
                            }
                            CommentService.LIZ.getClass();
                            CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
                            C1046450dEG c1046450dEG3 = displayCommentManager.LIZIZ;
                            Aweme aweme = null;
                            if (c1046450dEG3 != null) {
                                enterFrom2 = c1046450dEG3.getEnterFrom();
                            } else {
                                enterFrom2 = null;
                            }
                            C1046450dEG c1046450dEG4 = displayCommentManager.LIZIZ;
                            if (c1046450dEG4 != null) {
                                aweme = c1046450dEG4.c;
                            }
                            commentServiceLLLL2.LLILZ(enterFrom2, aweme, comment, "review_tab", null);
                        }

                        @Override // X.InterfaceC1052390dNq
                        public final void LIZ() {
                            String enterFrom2;
                            Aweme aweme;
                            VideoCommentPageParam videoCommentPageParam;
                            CommentService.LIZ.getClass();
                            CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
                            Comment comment2 = comment;
                            C1046450dEG c1046450dEG3 = displayCommentManager.LIZIZ;
                            if (c1046450dEG3 != null && (videoCommentPageParam = c1046450dEG3.e) != null) {
                                videoCommentPageParam.getAuthorUid();
                            }
                            commentServiceLLLL2.LLLII(comment2);
                            if (comment.isUserDigged()) {
                                comment.setUserBuried(false);
                            }
                            InterfaceC1041550d6M interfaceC1041550d6M2 = interfaceC1041550d6M;
                            if (interfaceC1041550d6M2 != null) {
                                interfaceC1041550d6M2.LJJIIJ();
                            }
                            if (z) {
                                displayCommentManager.LIZJ(comment);
                                return;
                            }
                            CommentService commentServiceLLLL3 = CommentServiceImpl.LLLL();
                            C1046450dEG c1046450dEG4 = displayCommentManager.LIZIZ;
                            if (c1046450dEG4 != null) {
                                enterFrom2 = c1046450dEG4.getEnterFrom();
                            } else {
                                enterFrom2 = null;
                            }
                            C1046450dEG c1046450dEG5 = displayCommentManager.LIZIZ;
                            if (c1046450dEG5 != null) {
                                aweme = c1046450dEG5.c;
                            } else {
                                aweme = null;
                            }
                            commentServiceLLLL3.LLILZ(enterFrom2, aweme, comment, "review_tab", null);
                        }
                    });
                }
            }
        }
    }, new InterfaceC1036670cyU() { // from class: X.0dKn
        @Override // X.InterfaceC1036670cyU
        public final void LJ(C1036730cya param) {
            Intrinsics.checkNotNullParameter(param, "param");
            this.a.LJFF(param.LIZ, null);
        }
    }, new InterfaceC1039750d3S() { // from class: X.0dKi
        @Override // X.InterfaceC1039750d3S
        public final void LJJII(int i, final Comment comment) {
            final FragmentActivity activity;
            Object objFindViewHolderForLayoutPosition;
            final InterfaceC1041550d6M interfaceC1041550d6M;
            CommentListAdapter commentListAdapter;
            RecyclerView recyclerView;
            DisplayCommentManager displayCommentManager = this.a;
            displayCommentManager.getClass();
            if (comment != null) {
                final boolean zIsUserDigged = comment.isUserDigged();
                Fragment fragment = displayCommentManager.LIZ;
                if (fragment != null && (activity = fragment.getActivity()) != null) {
                    C1046450dEG c1046450dEG = displayCommentManager.LIZIZ;
                    String enterFrom = null;
                    if (c1046450dEG != null && (commentListAdapter = c1046450dEG.d) != null && (recyclerView = commentListAdapter.c) != null) {
                        objFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(i);
                    } else {
                        objFindViewHolderForLayoutPosition = null;
                    }
                    if (objFindViewHolderForLayoutPosition instanceof InterfaceC1041550d6M) {
                        interfaceC1041550d6M = (InterfaceC1041550d6M) objFindViewHolderForLayoutPosition;
                    } else {
                        interfaceC1041550d6M = null;
                    }
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    C1041440d6B c1041440d6B = new C1041440d6B();
                    c1041440d6B.LIZLLL = comment.getAwemeId();
                    c1041440d6B.LIZIZ = comment.getCid();
                    C1046450dEG c1046450dEG2 = displayCommentManager.LIZIZ;
                    if (c1046450dEG2 != null) {
                        enterFrom = c1046450dEG2.getEnterFrom();
                    }
                    c1041440d6B.LIZ = enterFrom;
                    c1041440d6B.LJIIJ = String.valueOf(comment.getGroupId());
                    c1041440d6B.LJIIJJI = "1201";
                    c1041440d6B.LJIIL = ProfileManager.VERSION;
                    commentServiceLLLL.LLIZ(activity, zIsUserDigged, new C1050350dKY(c1041440d6B), new InterfaceC1050870dLO() { // from class: X.0dKh
                        @Override // X.InterfaceC1050870dLO
                        public final void LIZLLL() {
                            Comment comment2 = comment;
                            comment2.setUserBuried(!comment2.getUserBuried());
                            if (comment2.getUserDigged() == 1) {
                                comment2.setUserDigged(0);
                                comment2.setDiggCount(comment2.getDiggCount() - 1);
                            }
                            InterfaceC1041550d6M interfaceC1041550d6M2 = interfaceC1041550d6M;
                            if (interfaceC1041550d6M2 != null) {
                                interfaceC1041550d6M2.LJJIIJ();
                            }
                            CommentService.LIZ.getClass();
                            CommentServiceImpl.LLLL().LJJLIIIJ(activity);
                        }

                        @Override // X.InterfaceC1050870dLO
                        public final void LIZIZ(Exception exc) {
                            InterfaceC1041550d6M interfaceC1041550d6M2 = interfaceC1041550d6M;
                            if (interfaceC1041550d6M2 != null) {
                                interfaceC1041550d6M2.LJJIIJ();
                            }
                            CommentService.LIZ.getClass();
                            CommentServiceImpl.LLLL().LJIJI(activity, exc, zIsUserDigged);
                        }
                    });
                }
            }
        }
    }, new InterfaceC1042380d7h() { // from class: X.0dMe
        @Override // X.InterfaceC1042380d7h
        public final void LJIILIIL(C1042350d7e c1042350d7e, InterfaceC1051710dMk interfaceC1051710dMk) {
            Aweme aweme;
            InterfaceC1051880dN1 interfaceC1051880dN1;
            List<AbstractC1051800dMt> listLIZJ;
            DisplayCommentManager displayCommentManager = this.a;
            if (interfaceC1051710dMk == null) {
                displayCommentManager.getClass();
                return;
            }
            C1046450dEG c1046450dEG = displayCommentManager.LIZIZ;
            if (c1046450dEG != null) {
                c1046450dEG.h = interfaceC1051710dMk;
                c1046450dEG.g = c1042350d7e;
                C1051640dMd c1051640dMd = c1046450dEG.a;
                if (c1051640dMd != null && (listLIZJ = c1051640dMd.LIZJ(interfaceC1051710dMk.getId())) != null && interfaceC1051710dMk.LJ() >= 0 && interfaceC1051710dMk.LJ() <= listLIZJ.size()) {
                    if (interfaceC1051710dMk.getButtonStatus() == 2) {
                        displayCommentManager.LJ(interfaceC1051710dMk.getId(), listLIZJ.subList(RangesKt___RangesKt.coerceAtMost(interfaceC1051710dMk.LIZJ(), listLIZJ.size()), listLIZJ.size()));
                    } else {
                        displayCommentManager.LJ(interfaceC1051710dMk.getId(), listLIZJ.subList(RangesKt___RangesKt.coerceAtMost(interfaceC1051710dMk.LIZJ(), listLIZJ.size()), RangesKt___RangesKt.coerceAtMost(interfaceC1051710dMk.LIZ(), listLIZJ.size())));
                    }
                    InterfaceC1051710dMk interfaceC1051710dMk2 = displayCommentManager.LIZIZ.h;
                    if (interfaceC1051710dMk2 != null) {
                        interfaceC1051710dMk2.LJIIIZ(interfaceC1051710dMk.LJ());
                    }
                }
            }
            C1046450dEG c1046450dEG2 = displayCommentManager.LIZIZ;
            Long l = null;
            if (c1046450dEG2 != null) {
                aweme = c1046450dEG2.c;
            } else {
                aweme = null;
            }
            PostCommentManager postCommentManager = displayCommentManager.LIZJ;
            if (postCommentManager != null) {
                l = postCommentManager.e;
            }
            C1051670dMg.LIZ(new C1051700dMj(null, aweme, "hide_all_reply", String.valueOf(l), interfaceC1051710dMk.getParentCommentId()));
            C1046450dEG c1046450dEG3 = displayCommentManager.LIZIZ;
            if (c1046450dEG3 == null || (interfaceC1051880dN1 = c1046450dEG3.g) == null) {
                return;
            }
            interfaceC1051880dN1.LJLIIL(0);
        }

        @Override // X.InterfaceC1042380d7h
        public final void LJIIZILJ(C1042350d7e c1042350d7e, InterfaceC1051710dMk interfaceC1051710dMk) throws Resources.NotFoundException {
            C1051640dMd c1051640dMd;
            List<AbstractC1051800dMt> listLIZJ;
            C1045970dDU c1045970dDU;
            C1045970dDU c1045970dDU2;
            DisplayCommentManager displayCommentManager = this.a;
            if (interfaceC1051710dMk == null) {
                displayCommentManager.getClass();
                return;
            }
            C1046450dEG c1046450dEG = displayCommentManager.LIZIZ;
            if (c1046450dEG != null) {
                c1046450dEG.g = c1042350d7e;
                c1046450dEG.h = interfaceC1051710dMk;
            }
            PostCommentManager postCommentManager = displayCommentManager.LIZJ;
            if (postCommentManager != null) {
                postCommentManager.d = Long.valueOf(Long.parseLong(interfaceC1051710dMk.getParentCommentId()));
            }
            if (interfaceC1051710dMk.getButtonStatus() == 0) {
                if (!displayCommentManager.LIZLLL(3)) {
                    return;
                }
                C1046450dEG c1046450dEG2 = displayCommentManager.LIZIZ;
                if (c1046450dEG2 != null) {
                    c1045970dDU2 = c1046450dEG2.Yk1();
                } else {
                    c1045970dDU2 = new C1045970dDU();
                }
                Intrinsics.areEqual("force_request", "retry");
                c1045970dDU2.LJIILIIL = 3;
                displayCommentManager.LIZIZ(new C1046540dEP(new C1046280dDz(c1045970dDU2), 0L, Long.valueOf(Long.parseLong(interfaceC1051710dMk.getParentCommentId())), 1201, 1), interfaceC1051710dMk);
                return;
            }
            if (interfaceC1051710dMk.getButtonStatus() == 1) {
                if (!displayCommentManager.LIZLLL(10)) {
                    return;
                }
                C1046450dEG c1046450dEG3 = displayCommentManager.LIZIZ;
                if (c1046450dEG3 != null) {
                    c1045970dDU = c1046450dEG3.Yk1();
                } else {
                    c1045970dDU = new C1045970dDU();
                }
                Intrinsics.areEqual("load_more", "retry");
                c1045970dDU.LJIILIIL = 10;
                displayCommentManager.LIZIZ(new C1046540dEP(new C1046280dDz(c1045970dDU), interfaceC1051710dMk.getCursor(), Long.valueOf(Long.parseLong(interfaceC1051710dMk.getParentCommentId())), 1201, 1), interfaceC1051710dMk);
                return;
            }
            if (interfaceC1051710dMk.getButtonStatus() != 2) {
                return;
            }
            C1046450dEG c1046450dEG4 = displayCommentManager.LIZIZ;
            if (c1046450dEG4 != null && (c1051640dMd = c1046450dEG4.a) != null && (listLIZJ = c1051640dMd.LIZJ(interfaceC1051710dMk.getId())) != null && interfaceC1051710dMk.LJ() >= 0 && interfaceC1051710dMk.LJ() <= listLIZJ.size()) {
                if (interfaceC1051710dMk.getButtonStatus() == 2) {
                    displayCommentManager.LJ(interfaceC1051710dMk.getId(), listLIZJ.subList(RangesKt___RangesKt.coerceAtMost(interfaceC1051710dMk.LIZJ(), listLIZJ.size()), listLIZJ.size()));
                } else {
                    displayCommentManager.LJ(interfaceC1051710dMk.getId(), listLIZJ.subList(RangesKt___RangesKt.coerceAtMost(interfaceC1051710dMk.LIZJ(), listLIZJ.size()), RangesKt___RangesKt.coerceAtMost(interfaceC1051710dMk.LIZ(), listLIZJ.size())));
                }
                InterfaceC1051710dMk interfaceC1051710dMk2 = displayCommentManager.LIZIZ.h;
                if (interfaceC1051710dMk2 != null) {
                    interfaceC1051710dMk2.LJIIIZ(interfaceC1051710dMk.LJ());
                }
            }
            if (c1042350d7e == null) {
                return;
            }
            c1042350d7e.LJLIIL(0);
        }
    }, new InterfaceC1039770d3U() { // from class: X.0dMy
        @Override // X.InterfaceC1039770d3U
        public final void LJIJJLI(Comment comment) {
            this.a.LJI(comment);
        }
    }, new InterfaceC1039700d3N() { // from class: X.0dMu
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v4, types: [X.0dKm] */
        /* JADX WARN: Type inference failed for: r1v5, types: [X.0dMp] */
        @Override // X.InterfaceC1039700d3N
        public final void LJJIII(View view, final Comment comment, int i, ImageView imageView) {
            List<CommentImageStruct> imageList;
            int size;
            Aweme aweme;
            Long l;
            Long l2;
            FragmentActivity fragmentActivity;
            final List<C1051720dMl> list;
            String enterFrom;
            long jLongValue;
            Aweme aweme2;
            VideoCommentPageParam videoCommentPageParam;
            FragmentActivity activity;
            C1046450dEG c1046450dEG;
            C1046450dEG c1046450dEG2;
            C1051640dMd c1051640dMd;
            C1046450dEG c1046450dEG3;
            C1051640dMd c1051640dMd2;
            List<AbstractC1051800dMt> list2;
            Long groupId;
            List<CommentImageStruct> imageList2;
            Object orNull;
            FragmentActivity fragmentActivity2;
            Fragment fragment;
            FragmentActivity activity2;
            List<CommentImageStruct> imageList3;
            ICommentPostingManager iCommentPostingManager;
            Intrinsics.checkNotNullParameter(view, "view");
            final DisplayCommentManager displayCommentManager = this.a;
            displayCommentManager.getClass();
            String enterFrom2 = null;
            if (comment != null && (imageList = comment.getImageList()) != null && !imageList.isEmpty()) {
                PostCommentManager postCommentManager = displayCommentManager.LIZJ;
                if (postCommentManager != null && (iCommentPostingManager = postCommentManager.g) != null && iCommentPostingManager.isDuringPostingAndRetryOrToast(comment, AppMonitor.INSTANCE.getCurrentActivity(), new ALambdaS549S0200000_24(displayCommentManager, comment, 49))) {
                    return;
                }
                if (comment != null && (imageList3 = comment.getImageList()) != null) {
                    size = imageList3.size();
                } else {
                    size = 0;
                }
                if (i >= size) {
                    return;
                }
                C1046450dEG c1046450dEG4 = displayCommentManager.LIZIZ;
                if (c1046450dEG4 != null) {
                    aweme = c1046450dEG4.c;
                } else {
                    aweme = null;
                }
                PostCommentManager postCommentManager2 = displayCommentManager.LIZJ;
                if (postCommentManager2 != null) {
                    l = postCommentManager2.e;
                } else {
                    l = null;
                }
                String strValueOf = String.valueOf(l);
                PostCommentManager postCommentManager3 = displayCommentManager.LIZJ;
                if (postCommentManager3 != null) {
                    l2 = postCommentManager3.d;
                } else {
                    l2 = null;
                }
                C1051670dMg.LIZ(new C1051700dMj(comment, aweme, "click_pic_comment", strValueOf, String.valueOf(l2)));
                C1046450dEG c1046450dEG5 = displayCommentManager.LIZIZ;
                if (c1046450dEG5 != null && (fragment = c1046450dEG5.b) != null && (activity2 = fragment.getActivity()) != null) {
                    ActivityOptionsCompat.LIZIZ(R.anim.__res_0x7f0100be, 0, activity2);
                }
                if (!CommentEvaluatePageBuildExp.LIZ()) {
                    if (comment == null || (imageList2 = comment.getImageList()) == null || (orNull = CollectionsKt___CollectionsKt.getOrNull(imageList2, i)) == null) {
                        return;
                    }
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (!(currentActivity instanceof FragmentActivity) || (fragmentActivity2 = (FragmentActivity) currentActivity) == null) {
                        return;
                    }
                    Comment comment2 = new Comment();
                    comment2.setImageList(CollectionsKt__CollectionsJVMKt.listOf(orNull));
                    CommentService.LIZ.getClass();
                    C1051940dN7 c1051940dN7LLJJJIL = CommentServiceImpl.LLLL().LLJJJIL();
                    C1046450dEG c1046450dEG6 = displayCommentManager.LIZIZ;
                    if (c1046450dEG6 != null) {
                        enterFrom2 = c1046450dEG6.getEnterFrom();
                    }
                    c1051940dN7LLJJJIL.LIZLLL(new C1051980dNB(enterFrom2, CollectionsKt__CollectionsJVMKt.listOf(comment2), null, null, 12), new C1051960dN9("IMAGE", true, 0, 0, false, false, null, null, null, false, null, 8184));
                    c1051940dN7LLJJJIL.LIZJ(new C1051970dNA(fragmentActivity2, null, null, null, null, null, false, 254));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                PostCommentManager postCommentManager4 = displayCommentManager.LIZJ;
                if (postCommentManager4 != null && (c1046450dEG3 = postCommentManager4.b) != null && (c1051640dMd2 = c1046450dEG3.a) != null && (list2 = c1051640dMd2.LIZ) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list2) {
                        if (obj instanceof C1050850dLM) {
                            arrayList2.add(obj);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        C1050850dLM c1050850dLM = (C1050850dLM) next;
                        if (C1748690vUu.LIZIZ(c1050850dLM.LIZ.getImageList())) {
                            String str = c1050850dLM.LIZLLL;
                            if (comment != null) {
                                groupId = comment.getGroupId();
                            } else {
                                groupId = null;
                            }
                            if (Intrinsics.areEqual(str, String.valueOf(groupId))) {
                                arrayList3.add(next);
                            }
                        }
                    }
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        arrayList4.add(Boolean.valueOf(arrayList.add(((C1050850dLM) it2.next()).LIZ)));
                    }
                }
                if (comment == null) {
                    return;
                }
                Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                if (!(currentActivity2 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) currentActivity2) == null) {
                    return;
                }
                PostCommentManager postCommentManager5 = displayCommentManager.LIZJ;
                if (postCommentManager5 != null && (c1046450dEG2 = postCommentManager5.b) != null && (c1051640dMd = c1046450dEG2.a) != null) {
                    list = c1051640dMd.LIZIZ;
                } else {
                    list = null;
                }
                CommentService.LIZ.getClass();
                C1051940dN7 c1051940dN7LLJJJIL2 = CommentServiceImpl.LLLL().LLJJJIL();
                C1046450dEG c1046450dEG7 = displayCommentManager.LIZIZ;
                if (c1046450dEG7 != null) {
                    enterFrom = c1046450dEG7.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                C1051980dNB c1051980dNB = new C1051980dNB(enterFrom, arrayList, null, null, 12);
                Long groupId2 = comment.getGroupId();
                if (groupId2 != null) {
                    jLongValue = groupId2.longValue();
                } else {
                    jLongValue = 0;
                }
                CommentRoot commentRoot = new CommentRoot(String.valueOf(jLongValue), "1201");
                Long lValueOf = Long.valueOf(jLongValue);
                PostCommentManager postCommentManager6 = displayCommentManager.LIZJ;
                if (postCommentManager6 != null && (c1046450dEG = postCommentManager6.b) != null) {
                    aweme2 = c1046450dEG.c;
                } else {
                    aweme2 = null;
                }
                commentRoot.setGroupData(new C1051920dN5(lValueOf, aweme2));
                int iIndexOf = arrayList.indexOf(comment);
                C1046450dEG c1046450dEG8 = displayCommentManager.LIZIZ;
                if (c1046450dEG8 != null) {
                    videoCommentPageParam = c1046450dEG8.e;
                } else {
                    videoCommentPageParam = null;
                }
                Integer numValueOf = null;
                BravoInputConfig bravoInputConfig = new BravoInputConfig(CommentPublishScene.PRODUCT_EVALUATION, null, new InputAreaConfig(true, null, -1, null), null, null, null, new WordCountConfig(true, 0, false), new ImagesPreviewConfig(CommentMultiImageCountSetting.LIZ()), null, null, null, null, false, null, new CompatConfig(null, true, null, null, 32));
                bravoInputConfig.setRichEditorConfig(new RichEditorConfig(false, false, false, true, true, true, true, true, true, true, null, new ArrayList(), false));
                bravoInputConfig.setFastEmojiConfig(new FastEmojiConfig(CollectionsKt__CollectionsKt.emptyList(), false));
                bravoInputConfig.setDisableCommentStrategy(new IDisableCommentStrategy() { // from class: X.0dMn
                    @Override // com.ss.android.ugc.aweme.comment.param.IDisableCommentStrategy
                    public final boolean LIZIZ() {
                        List<C1051720dMl> list3 = list;
                        Comment comment3 = comment;
                        return !C1051730dMm.LIZ(list3, comment3, comment3.getGroupId());
                    }

                    @Override // com.ss.android.ugc.aweme.comment.param.IDisableCommentStrategy
                    public final String LIZ() {
                        Resources resourcesLIZLLL;
                        String string;
                        Activity currentActivity3 = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity3 == null || (resourcesLIZLLL = C618600O7z.LIZLLL(currentActivity3)) == null || (string = resourcesLIZLLL.getString(R.string.__res_0x7f110a3d)) == null) {
                            return "";
                        }
                        return string;
                    }
                });
                c1051940dN7LLJJJIL2.LJI(c1051980dNB, new C1051950dN8(commentRoot, iIndexOf, i, videoCommentPageParam, false, true, false, false, true, bravoInputConfig, false, null, false, 27088));
                c1051940dN7LLJJJIL2.LJ(new InterfaceC1038170d0u() { // from class: X.0dKl
                    @Override // X.InterfaceC1038170d0u
                    public final void LJIL(C1040310d4M c1040310d4M) {
                    }

                    @Override // X.InterfaceC1038170d0u
                    public final void LIZLLL(Comment comment3, int i2, C1040310d4M c1040310d4M) {
                        InterfaceC1041550d6M interfaceC1041550d6M;
                        CommentListAdapter commentListAdapter;
                        RecyclerView recyclerView;
                        CommentListAdapter commentListAdapter2;
                        String cid;
                        C1046450dEG c1046450dEG9 = displayCommentManager.LIZIZ;
                        Object objFindViewHolderForLayoutPosition = null;
                        if (c1046450dEG9 != null && (commentListAdapter2 = c1046450dEG9.d) != null) {
                            if (comment3 != null) {
                                cid = comment3.getCid();
                            } else {
                                cid = null;
                            }
                            i2 = commentListAdapter2.LLLLJI(307, cid);
                        }
                        C1046450dEG c1046450dEG10 = displayCommentManager.LIZIZ;
                        if (c1046450dEG10 != null && (commentListAdapter = c1046450dEG10.d) != null && (recyclerView = commentListAdapter.c) != null) {
                            objFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(i2);
                        }
                        if ((objFindViewHolderForLayoutPosition instanceof InterfaceC1041550d6M) && (interfaceC1041550d6M = (InterfaceC1041550d6M) objFindViewHolderForLayoutPosition) != null) {
                            interfaceC1041550d6M.t1(c1040310d4M);
                        }
                    }
                });
                c1051940dN7LLJJJIL2.LJII(new InterfaceC1036670cyU() { // from class: X.0dKm
                    @Override // X.InterfaceC1036670cyU
                    public final void LJ(C1036730cya param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        displayCommentManager.LJFF(param.LIZ, param.LIZJ);
                    }
                });
                c1051940dN7LLJJJIL2.LJIIIZ(new AbstractC1054300dQv() { // from class: X.0dMp
                    @Override // X.AbstractC1054300dQv
                    public final void LJ(Comment comment3) {
                        PostCommentManager postCommentManager7 = displayCommentManager.LIZJ;
                        if (postCommentManager7 != null) {
                            postCommentManager7.LJ(comment3);
                        }
                    }

                    @Override // X.AbstractC1054300dQv
                    public final void LJFF(CommentResponse commentResponse) {
                        PostCommentManager postCommentManager7 = displayCommentManager.LIZJ;
                        if (postCommentManager7 != null) {
                            postCommentManager7.LJFF(commentResponse);
                        }
                    }

                    @Override // X.AbstractC1054300dQv
                    public final void LIZLLL(Exception exc, int i2, Comment comment3) {
                        PostCommentManager postCommentManager7 = displayCommentManager.LIZJ;
                        if (postCommentManager7 != null) {
                            postCommentManager7.LIZLLL(comment3, exc);
                        }
                    }
                });
                Fragment fragment2 = displayCommentManager.LIZ;
                if (fragment2 != null && (activity = fragment2.getActivity()) != null && activity.findViewById(R.id.eaf) != null) {
                    numValueOf = Integer.valueOf(R.id.eaf);
                }
                c1051940dN7LLJJJIL2.LIZJ(new C1051970dNA(fragmentActivity, numValueOf, null, null, null, null, false, 252));
            }
        }
    }));

    public static List LIZ(CommentListAdapter commentListAdapter) {
        List<AbstractC1051800dMt> list;
        ArrayList arrayList = new ArrayList();
        if (commentListAdapter != null && (list = commentListAdapter.d) != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public final void LJI(Comment comment) {
        InputControllerBravo inputControllerBravo;
        ICommentPostingManager iCommentPostingManager;
        Integer numValueOf;
        if (comment == null) {
            return;
        }
        PostCommentManager postCommentManager = this.LIZJ;
        if (postCommentManager != null && (iCommentPostingManager = postCommentManager.g) != null) {
            List<CommentImageStruct> imageList = comment.getImageList();
            if (imageList != null) {
                numValueOf = Integer.valueOf(imageList.size());
            } else {
                numValueOf = null;
            }
            iCommentPostingManager.commentRetrySendMob(numValueOf);
        }
        PostCommentManager postCommentManager2 = this.LIZJ;
        if (postCommentManager2 != null && (inputControllerBravo = (InputControllerBravo) postCommentManager2.i.getValue()) != null) {
            ((InterfaceC1051330dM8) inputControllerBravo.LJ.getValue()).LIZIZ().LIZ(comment);
        }
    }

    public final boolean LIZLLL(int i) throws NumberFormatException {
        InterfaceC1051710dMk interfaceC1051710dMk;
        List<AbstractC1051800dMt> listLIZJ;
        C1046450dEG c1046450dEG = this.LIZIZ;
        if (c1046450dEG != null && (interfaceC1051710dMk = c1046450dEG.h) != null) {
            C1051640dMd c1051640dMd = c1046450dEG.a;
            Integer numValueOf = null;
            if (c1051640dMd != null) {
                listLIZJ = c1051640dMd.LIZJ(interfaceC1051710dMk.getId());
            } else {
                listLIZJ = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("needRequestOrExpand: replyComments num=");
            if (listLIZJ != null) {
                numValueOf = Integer.valueOf(listLIZJ.size());
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
            if (listLIZJ != null && interfaceC1051710dMk.LIZ() < listLIZJ.size()) {
                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(interfaceC1051710dMk.LIZ() + i, listLIZJ.size());
                LJII(interfaceC1051710dMk.getId(), listLIZJ.subList(interfaceC1051710dMk.LIZ(), iCoerceAtMost));
                interfaceC1051710dMk.LJIIIZ(iCoerceAtMost - interfaceC1051710dMk.LIZIZ());
                InterfaceC1051880dN1 interfaceC1051880dN1 = this.LIZIZ.g;
                if (interfaceC1051880dN1 != null) {
                    if (interfaceC1051710dMk.LIZ() >= listLIZJ.size() && !interfaceC1051710dMk.isHasMore()) {
                        interfaceC1051880dN1.LJLIIL(2);
                        return false;
                    }
                    interfaceC1051880dN1.LJLIIL(1);
                    return false;
                }
                return false;
            }
        }
        return true;
    }

    public final void LIZJ(Comment comment) {
        Aweme aweme;
        User user;
        String enterFrom;
        Long l;
        Long l2;
        String eventType;
        C1046450dEG c1046450dEG = this.LIZIZ;
        String enterFrom2 = null;
        if (c1046450dEG != null) {
            aweme = c1046450dEG.c;
        } else {
            aweme = null;
        }
        if (comment != null && (user = comment.getUser()) != null && aweme != null) {
            String strLJIIIZ = C1044620dBJ.LJIIIZ(comment);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            C1046450dEG c1046450dEG2 = this.LIZIZ;
            if (c1046450dEG2 != null) {
                enterFrom = c1046450dEG2.getEnterFrom();
            } else {
                enterFrom = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            String aid = aweme.getAid();
            String str = "";
            if (aid == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            String authorUid = aweme.getAuthorUid();
            if (authorUid == null) {
                authorUid = "";
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            eventMapBuilderNewBuilder.appendParam("comment_id", comment.getCid());
            eventMapBuilderNewBuilder.appendParam("comment_category", strLJIIIZ);
            eventMapBuilderNewBuilder.appendParam("is_author", C10W6.LJJ(aweme.getAuthorUid()) ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("comment_relation_tag", C1035290cwG.LIZIZ(user));
            eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
            eventMapBuilderNewBuilder.appendParam("is_success", 0);
            eventMapBuilderNewBuilder.appendParam("one_level_comment_id", C1044620dBJ.LJIIZILJ(comment));
            eventMapBuilderNewBuilder.appendParam("parent_comment_id", C1044620dBJ.LJIJ(comment));
            eventMapBuilderNewBuilder.appendParam("comment_user_id", user.getUid());
            eventMapBuilderNewBuilder.appendParam("contain_audio", C1044620dBJ.LJ(comment));
            eventMapBuilderNewBuilder.appendParam("comment_board_tab_name", "review_tab");
            eventMapBuilderNewBuilder.appendParam("review_id", comment.getGroupId());
            eventMapBuilderNewBuilder.appendParam("sort_tags", comment.getSortTags());
            C1044620dBJ.LIZ("parent_sort_tags", comment.getParentSortTags(), eventMapBuilderNewBuilder);
            eventMapBuilderNewBuilder.appendParam("product_scene", "comment_product_tab");
            PostCommentManager postCommentManager = this.LIZJ;
            if (postCommentManager != null) {
                l = postCommentManager.e;
            } else {
                l = null;
            }
            eventMapBuilderNewBuilder.appendParam("product_id", l);
            PostCommentManager postCommentManager2 = this.LIZJ;
            if (postCommentManager2 != null) {
                l2 = postCommentManager2.d;
            } else {
                l2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("product_comment_id", l2);
            SchoolService schoolService = SchoolService.INSTANCE;
            C2025607pr c2025607pr = new C2025607pr();
            C1046450dEG c1046450dEG3 = this.LIZIZ;
            if (c1046450dEG3 != null) {
                VideoCommentPageParam videoCommentPageParam = c1046450dEG3.e;
                if (videoCommentPageParam != null && (eventType = videoCommentPageParam.getEventType()) != null) {
                    str = eventType;
                }
            } else {
                str = null;
            }
            c2025607pr.LIZIZ = str;
            C1046450dEG c1046450dEG4 = this.LIZIZ;
            if (c1046450dEG4 != null) {
                enterFrom2 = c1046450dEG4.getEnterFrom();
            }
            c2025607pr.LIZ = enterFrom2;
            schoolService.LJ(aweme, new C2025707ps(c2025607pr), new ALambdaS941S0100000_4(eventMapBuilderNewBuilder, 27));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("like_comment", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.DisplayCommentManager", "com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.DisplayCommentManager", "mobDigg", "(Lcom/ss/android/ugc/aweme/comment/model/Comment;Z)V", "0");
        }
    }

    public final void LIZIZ(C1046540dEP requestParam, InterfaceC1051710dMk struct) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        Intrinsics.checkNotNullParameter(struct, "struct");
        C1046450dEG c1046450dEG = this.LIZIZ;
        if (c1046450dEG != null) {
            c1046450dEG.f = true;
            if (c1046450dEG.f) {
                C1050530dKq.a.getClass();
                Observable<CommentItemList> observableSubscribeOn = C1050530dKq.b.request(requestParam).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                observableSubscribeOn.observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<CommentItemList>() { // from class: X.0dMc
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        this.a.LIZIZ.f = false;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
                    /* JADX WARN: Removed duplicated region for block: B:77:0x0114  */
                    @Override // io.reactivex.Observer
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onNext(com.ss.android.ugc.aweme.comment.model.CommentItemList r9) throws java.lang.NumberFormatException {
                        /*
                            Method dump skipped, instructions count: 278
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1051630dMc.onNext(java.lang.Object):void");
                    }
                });
            }
        }
    }

    public DisplayCommentManager(Fragment fragment, C1046450dEG c1046450dEG) {
        this.LIZ = fragment;
        this.LIZIZ = c1046450dEG;
    }

    public final void LJ(String str, List list) {
        int iLIZIZ;
        AbstractC1051800dMt abstractC1051800dMt;
        C1051640dMd c1051640dMd;
        C1051640dMd c1051640dMd2;
        List<AbstractC1051800dMt> list2;
        C1051640dMd c1051640dMd3;
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            C1046450dEG c1046450dEG = this.LIZIZ;
            if (c1046450dEG != null && (c1051640dMd3 = c1046450dEG.a) != null) {
                iLIZIZ = c1051640dMd3.LIZIZ(str);
            } else {
                iLIZIZ = -1;
            }
            if (iLIZIZ - list.size() >= 0) {
                C1046450dEG c1046450dEG2 = this.LIZIZ;
                CommentListAdapter commentListAdapter = null;
                if (c1046450dEG2 != null && (c1051640dMd2 = c1046450dEG2.a) != null && (list2 = c1051640dMd2.LIZ) != null) {
                    abstractC1051800dMt = list2.get(iLIZIZ);
                } else {
                    abstractC1051800dMt = null;
                }
                boolean z = abstractC1051800dMt instanceof InterfaceC1051710dMk;
                C1046450dEG c1046450dEG3 = this.LIZIZ;
                if (c1046450dEG3 != null) {
                    commentListAdapter = c1046450dEG3.d;
                }
                List listLIZ = LIZ(commentListAdapter);
                C1046450dEG c1046450dEG4 = this.LIZIZ;
                if (c1046450dEG4 != null && (c1051640dMd = c1046450dEG4.a) != null) {
                    List<AbstractC1051800dMt> list3 = c1051640dMd.LIZ;
                    if (list3 != null) {
                        list3.removeAll(list);
                    }
                    CommentListAdapter commentListAdapter2 = this.LIZIZ.d;
                    if (commentListAdapter2 != null) {
                        C1680806bL.LIZ(commentListAdapter2, listLIZ, commentListAdapter2.d);
                    }
                }
            }
        }
    }

    public final void LJFF(final Comment comment, final Function1<? super String, Unit> function1) {
        ICommentPostingManager iCommentPostingManager;
        Aweme aweme;
        VideoCommentPageParam videoCommentPageParam;
        String eventType;
        Long l;
        VideoCommentPageParam videoCommentPageParam2;
        if (comment == null) {
            return;
        }
        comment.setServiceId(1201);
        PostCommentManager postCommentManager = this.LIZJ;
        if (postCommentManager != null && (iCommentPostingManager = postCommentManager.g) != null && !iCommentPostingManager.isDuringPostingAndRetryOrToast(comment, AppMonitor.INSTANCE.getCurrentActivity(), new ALambdaS549S0200000_24(this, comment, 47))) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            CommentActionParams commentActionParams = new CommentActionParams((FragmentActivity) currentActivity);
            C1046450dEG c1046450dEG = this.LIZIZ;
            Long l2 = null;
            if (c1046450dEG != null) {
                aweme = c1046450dEG.c;
            } else {
                aweme = null;
            }
            commentActionParams.LJI = C1050820dLJ.LIZ(aweme);
            commentActionParams.LJIIIIZZ = comment;
            C1046450dEG c1046450dEG2 = this.LIZIZ;
            if (c1046450dEG2 != null && (videoCommentPageParam = c1046450dEG2.e) != null) {
                videoCommentPageParam.setLongPanelStrategy("product");
                videoCommentPageParam.setLongPressSupportShareIm(false);
            } else {
                videoCommentPageParam = null;
            }
            commentActionParams.LJIIL = videoCommentPageParam;
            if (videoCommentPageParam != null) {
                C1054560dRL.LIZ(videoCommentPageParam, new InterfaceC1051350dMA() { // from class: com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.DisplayCommentManager$onCommentItemLongClick$actionParams$1$2
                    @Override // X.InterfaceC1051350dMA
                    public final InterfaceC1051350dMA SE() {
                        return null;
                    }

                    @Override // X.InterfaceC1051350dMA
                    public final ITrackContext mh() {
                        return null;
                    }

                    @Override // X.InterfaceC1051350dMA
                    public final InterfaceC1051350dMA referrerTrackNode() {
                        return null;
                    }

                    @Override // X.InterfaceC1051350dMA
                    public final void nh(C03B7 params, String eventName) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS549S0200000_24(params, this.a, 48));
                        c1060860dbVLIZ.LIZIZ = eventName;
                        c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.COPY_COMMENT, SupportedCmtTrackChainEvents.DELETE_COMMENT, SupportedCmtTrackChainEvents.CLICK_REPORT, SupportedCmtTrackChainEvents.REPORT_COMMENT);
                    }
                });
            }
            commentActionParams.LJIIJJI = false;
            C1046450dEG c1046450dEG3 = this.LIZIZ;
            if (c1046450dEG3 != null && (videoCommentPageParam2 = c1046450dEG3.e) != null) {
                eventType = videoCommentPageParam2.getEventType();
            } else {
                eventType = null;
            }
            commentActionParams.LJIIIZ = eventType;
            commentActionParams.LJIILIIL = false;
            PostCommentManager postCommentManager2 = this.LIZJ;
            if (postCommentManager2 != null) {
                l = postCommentManager2.e;
            } else {
                l = null;
            }
            String strValueOf = String.valueOf(l);
            PostCommentManager postCommentManager3 = this.LIZJ;
            if (postCommentManager3 != null) {
                l2 = postCommentManager3.d;
            }
            C1051670dMg.LIZ(new C1051700dMj(null, null, "tap_comment", strValueOf, String.valueOf(l2)));
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LLJZIJLIL(commentActionParams, new InterfaceC1050680dL5() { // from class: X.0dKp
                @Override // X.InterfaceC1050680dL5
                public final InterfaceC1064850dhw LIZ() {
                    return null;
                }

                @Override // X.InterfaceC1050680dL5
                public final InterfaceC1050660dL3 LIZIZ(String tag, String str) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Function1<String, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(tag);
                    }
                    if (Intrinsics.areEqual(tag, "delete")) {
                        final DisplayCommentManager displayCommentManager = this;
                        final Comment comment2 = comment;
                        return new InterfaceC1050660dL3() { // from class: X.0dKo
                            @Override // X.InterfaceC1050660dL3
                            public final void LIZ(int i, CommentActionParams actionParams) {
                                Aweme aweme2;
                                String aid;
                                String enterFrom;
                                String authorUid;
                                String uid;
                                String authorUid2;
                                String str2;
                                int awemeType;
                                Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                                final DisplayCommentManager displayCommentManager2 = displayCommentManager;
                                C1050850dLM c1050850dLM = new C1050850dLM(comment2);
                                displayCommentManager2.getClass();
                                Comment comment3 = c1050850dLM.LIZ;
                                C1046450dEG c1046450dEG4 = displayCommentManager2.LIZIZ;
                                String enterFrom2 = null;
                                if (c1046450dEG4 != null) {
                                    aweme2 = c1046450dEG4.c;
                                } else {
                                    aweme2 = null;
                                }
                                CommentService.LIZ.getClass();
                                CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                                if (aweme2 != null) {
                                    aid = aweme2.getAid();
                                } else {
                                    aid = null;
                                }
                                C1046450dEG c1046450dEG5 = displayCommentManager2.LIZIZ;
                                if (c1046450dEG5 != null) {
                                    enterFrom = c1046450dEG5.getEnterFrom();
                                } else {
                                    enterFrom = null;
                                }
                                String cid = comment3.getCid();
                                if (aweme2 != null) {
                                    authorUid = aweme2.getAuthorUid();
                                } else {
                                    authorUid = null;
                                }
                                User user = comment3.getUser();
                                if (user != null) {
                                    uid = user.getUid();
                                } else {
                                    uid = null;
                                }
                                String strLJIJ = C1044620dBJ.LJIJ(comment3);
                                String strLJIIIZ = C1044620dBJ.LJIIIZ(comment3);
                                if (aweme2 != null) {
                                    authorUid2 = aweme2.getAuthorUid();
                                } else {
                                    authorUid2 = null;
                                }
                                if (C10W6.LJJ(authorUid2)) {
                                    str2 = ProfileManager.VERSION;
                                } else {
                                    str2 = "0";
                                }
                                if (aweme2 != null) {
                                    awemeType = aweme2.getAwemeType();
                                } else {
                                    awemeType = -2;
                                }
                                commentServiceLLLL.LLFZ(new C1054700dRZ("", aid, enterFrom, cid, authorUid, uid, strLJIJ, strLJIIIZ, -1, -1, str2, "comments_from_me", "0", comment3, 0, 0, awemeType, "review_tab", null, null, C1044620dBJ.LJIIZILJ(comment3), Integer.valueOf(C1044620dBJ.LJ(comment3)), 0, 0, 0, 0, 0, null, null, null, 0, null, new InterfaceC1051350dMA() { // from class: com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.DisplayCommentManager$mobDelete$1
                                    @Override // X.InterfaceC1051350dMA
                                    public final InterfaceC1051350dMA SE() {
                                        return null;
                                    }

                                    @Override // X.InterfaceC1051350dMA
                                    public final ITrackContext mh() {
                                        return null;
                                    }

                                    @Override // X.InterfaceC1051350dMA
                                    public final InterfaceC1051350dMA referrerTrackNode() {
                                        return null;
                                    }

                                    @Override // X.InterfaceC1051350dMA
                                    public final void nh(C03B7 params, String eventName) {
                                        Intrinsics.checkNotNullParameter(params, "params");
                                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                                        C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS549S0200000_24(params, displayCommentManager2, 46));
                                        c1060860dbVLIZ.LIZIZ = eventName;
                                        c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.DELETE_COMMENT);
                                    }
                                }, -3358720, 1));
                                final Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                                if (!NetworkUtils.isNetworkAvailable(currentActivity2)) {
                                    DmtToast.makeNeutralToast(currentActivity2, R.string.__res_0x7f11187b).show();
                                    return;
                                }
                                final String str3 = c1050850dLM.LIZJ;
                                if (str3 == null) {
                                    return;
                                }
                                C1050530dKq c1050530dKq = C1050530dKq.a;
                                C1046450dEG c1046450dEG6 = displayCommentManager2.LIZIZ;
                                if (c1046450dEG6 != null) {
                                    enterFrom2 = c1046450dEG6.getEnterFrom();
                                }
                                C1050320dKV c1050320dKV = new C1050320dKV(str3, enterFrom2);
                                c1050530dKq.getClass();
                                Observable<BaseCommentResponse> observableSubscribeOn = C1050530dKq.c.request(c1050320dKV).subscribeOn(Schedulers.io());
                                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                                observableSubscribeOn.observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<BaseCommentResponse>() { // from class: X.0dMf
                                    @Override // io.reactivex.Observer
                                    public final void onComplete() {
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onSubscribe(Disposable d) {
                                        Intrinsics.checkNotNullParameter(d, "d");
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onError(Throwable e) {
                                        Intrinsics.checkNotNullParameter(e, "e");
                                        displayCommentManager2.getClass();
                                        Activity activity = currentActivity2;
                                        if (activity != null) {
                                            DuxToast.showText(activity, R.string.__res_0x7f111767);
                                        }
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onNext(BaseCommentResponse t2) {
                                        Intrinsics.checkNotNullParameter(t2, "t");
                                        DisplayCommentManager displayCommentManager3 = displayCommentManager2;
                                        String str4 = str3;
                                        if (str4 == null) {
                                            displayCommentManager3.getClass();
                                        } else {
                                            C1046450dEG c1046450dEG7 = displayCommentManager3.LIZIZ;
                                            if (c1046450dEG7 != null) {
                                                C1051640dMd c1051640dMd = c1046450dEG7.a;
                                                if (c1051640dMd != null && !CollectionUtils.isEmpty(c1051640dMd.LIZ)) {
                                                    List<AbstractC1051800dMt> list = c1051640dMd.LIZ;
                                                    Intrinsics.checkNotNull(list);
                                                    int size = list.size();
                                                    int i2 = 0;
                                                    while (true) {
                                                        if (i2 >= size) {
                                                            break;
                                                        }
                                                        List<AbstractC1051800dMt> list2 = c1051640dMd.LIZ;
                                                        Intrinsics.checkNotNull(list2);
                                                        AbstractC1051800dMt abstractC1051800dMt = list2.get(i2);
                                                        if (abstractC1051800dMt instanceof C1050850dLM) {
                                                            C1050850dLM c1050850dLM2 = (C1050850dLM) abstractC1051800dMt;
                                                            if (Intrinsics.areEqual(c1050850dLM2.LIZ.getCid(), str4)) {
                                                                C1051720dMl c1051720dMlLIZLLL = c1051640dMd.LIZLLL(String.valueOf(c1050850dLM2.LIZ.getGroupId()));
                                                                if (c1051720dMlLIZLLL != null) {
                                                                    int iIndexOf = ((ArrayList) c1051720dMlLIZLLL.LIZIZ).indexOf(c1050850dLM2);
                                                                    C1051680dMh c1051680dMh = c1051720dMlLIZLLL.LIZJ;
                                                                    if (c1051680dMh != null) {
                                                                        int i3 = c1051680dMh.LJII;
                                                                        if (iIndexOf < i3) {
                                                                            c1051680dMh.LJII = RangesKt___RangesKt.coerceAtLeast(i3 - 1, 0);
                                                                        }
                                                                        c1051680dMh.LJIIIZ(c1051680dMh.LJI - 1);
                                                                        c1051680dMh.LJIIJJI(c1051680dMh.LIZLLL() - 1);
                                                                    }
                                                                    ((ArrayList) c1051720dMlLIZLLL.LIZIZ).remove(c1050850dLM2);
                                                                }
                                                            }
                                                        }
                                                        i2++;
                                                    }
                                                }
                                                CommentListAdapter commentListAdapter = c1046450dEG7.d;
                                                if (commentListAdapter != null) {
                                                    commentListAdapter.LLLLIL(307, str4);
                                                }
                                            }
                                        }
                                        Activity activity = currentActivity2;
                                        if (activity != null) {
                                            DuxToast.showText(activity, R.string.__res_0x7f111768);
                                        }
                                    }
                                });
                            }
                        };
                    }
                    if (Intrinsics.areEqual(tag, "report")) {
                        final Comment comment3 = comment;
                        final DisplayCommentManager displayCommentManager2 = this;
                        return new InterfaceC1050660dL3() { // from class: X.0dKr
                            @Override // X.InterfaceC1050660dL3
                            public final void LIZ(int i, CommentActionParams actionParams) {
                                Aweme aweme2;
                                Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                                CommentService.LIZ.getClass();
                                CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                                Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                                Comment comment4 = comment3;
                                C1046450dEG c1046450dEG4 = displayCommentManager2.LIZIZ;
                                if (c1046450dEG4 != null) {
                                    aweme2 = c1046450dEG4.c;
                                } else {
                                    aweme2 = null;
                                }
                                commentServiceLLLL.LLIZLLLIL(currentActivity2, new ReportCommentParam(aweme2, comment4));
                            }
                        };
                    }
                    return null;
                }
            });
        }
    }

    public final void LJII(String str, List<? extends AbstractC1051800dMt> list) throws NumberFormatException {
        final InterfaceC1051710dMk interfaceC1051710dMk;
        Aweme aweme;
        String enterFrom;
        String aid;
        String parentCommentId;
        Integer num;
        Long lLJI;
        Long lLJI2;
        VideoCommentPageParam videoCommentPageParam;
        C1046450dEG c1046450dEG;
        C1051640dMd c1051640dMd;
        int iLIZIZ;
        C1046450dEG c1046450dEG2;
        String parentCommentId2 = null;
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty() && (c1046450dEG = this.LIZIZ) != null && (c1051640dMd = c1046450dEG.a) != null && (iLIZIZ = c1051640dMd.LIZIZ(str)) >= 0 && (c1046450dEG2 = this.LIZIZ) != null && c1046450dEG2.a != null) {
            List listLIZ = LIZ(c1046450dEG2.d);
            C1051640dMd c1051640dMd2 = this.LIZIZ.a;
            if (c1051640dMd2 != null) {
                if (list != null && !CollectionUtils.isEmpty(c1051640dMd2.LIZ)) {
                    List<AbstractC1051800dMt> list2 = c1051640dMd2.LIZ;
                    Intrinsics.checkNotNull(list2);
                    AbstractC1051800dMt abstractC1051800dMt = list2.get(iLIZIZ);
                    if (abstractC1051800dMt instanceof C1051780dMr) {
                        List<AbstractC1051800dMt> list3 = c1051640dMd2.LIZ;
                        if (list3 != null) {
                            list3.addAll(iLIZIZ, list);
                        }
                        try {
                            String str2 = ((C1051780dMr) abstractC1051800dMt).LIZJ;
                            if (str2 != null) {
                                List<C1051720dMl> list4 = c1051640dMd2.LIZIZ;
                                Intrinsics.checkNotNull(list4);
                                Integer numValueOf = Integer.valueOf(str2);
                                Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(...)");
                                C1051720dMl c1051720dMl = (C1051720dMl) ((ArrayList) list4).get(numValueOf.intValue());
                                if (!c1051720dMl.LIZIZ.containsAll(list)) {
                                    C1051640dMd.LJFF(c1051720dMl.LIZIZ, TypeIntrinsics.asMutableList(list));
                                    ((ArrayList) c1051720dMl.LIZIZ).addAll(list);
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.com33.man.pro112", "adandca", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
                CommentListAdapter commentListAdapter = this.LIZIZ.d;
                if (commentListAdapter != null) {
                    C1680806bL.LIZ(commentListAdapter, listLIZ, commentListAdapter.d);
                }
            }
        }
        C1046450dEG c1046450dEG3 = this.LIZIZ;
        if (c1046450dEG3 != null) {
            interfaceC1051710dMk = c1046450dEG3.h;
            aweme = c1046450dEG3.c;
        } else {
            interfaceC1051710dMk = null;
            aweme = null;
        }
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        C1046450dEG c1046450dEG4 = this.LIZIZ;
        if (c1046450dEG4 != null) {
            enterFrom = c1046450dEG4.getEnterFrom();
        } else {
            enterFrom = "";
        }
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (interfaceC1051710dMk != null) {
            parentCommentId = interfaceC1051710dMk.getParentCommentId();
        } else {
            parentCommentId = null;
        }
        if (aweme != null && aweme.isAwemeFromXiGua()) {
            num = 1;
        } else {
            num = null;
        }
        if (interfaceC1051710dMk != null) {
            lLJI = interfaceC1051710dMk.LJI();
        } else {
            lLJI = null;
        }
        String strValueOf = String.valueOf(lLJI);
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (interfaceC1051710dMk != null) {
            lLJI2 = interfaceC1051710dMk.LJI();
        } else {
            lLJI2 = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(curUserId, String.valueOf(lLJI2));
        C1046450dEG c1046450dEG5 = this.LIZIZ;
        if (c1046450dEG5 != null) {
            videoCommentPageParam = c1046450dEG5.e;
        } else {
            videoCommentPageParam = null;
        }
        if (interfaceC1051710dMk != null) {
            parentCommentId2 = interfaceC1051710dMk.getParentCommentId();
        }
        commentServiceLLLL.LLILIL(new C1054690dRY(enterFrom, aid, parentCommentId, num, false, "", 0, strValueOf, zAreEqual, videoCommentPageParam, null, null, "review_tab", parentCommentId2, null, null, null, 0, null, null, null, new InterfaceC1051350dMA() { // from class: com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.DisplayCommentManager$mobShowMoreReply$1
            @Override // X.InterfaceC1051350dMA
            public final InterfaceC1051350dMA SE() {
                return null;
            }

            @Override // X.InterfaceC1051350dMA
            public final ITrackContext mh() {
                return null;
            }

            @Override // X.InterfaceC1051350dMA
            public final InterfaceC1051350dMA referrerTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1051350dMA
            public final void nh(C03B7 params, String eventName) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS298S0300000_24(params, this.a, interfaceC1051710dMk, 18));
                c1060860dbVLIZ.LIZIZ = eventName;
                c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.SHOW_MORE_REPLY);
            }
        }, null, null, null, null, null, null, null, null, null, null, -2143232));
    }
}
