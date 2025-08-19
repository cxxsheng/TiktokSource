package com.ss.android.ugc.aweme.replytree.replylist.viewmodel;

import X.C1006140cBF;
import X.C1037980d0b;
import X.C1041120d5f;
import X.C1042830d8Q;
import X.C1043210d92;
import X.C1043750d9u;
import X.C1044770dBY;
import X.C1045810dDE;
import X.C1045850dDI;
import X.C1045880dDL;
import X.C1046460dEH;
import X.C1047100dFJ;
import X.C1049850dJk;
import X.C1052020dNF;
import X.C1570550qra;
import X.C16EP;
import X.C510740Jtl;
import X.InterfaceC1043310d9C;
import X.InterfaceC1044810dBc;
import X.InterfaceC1512505pI;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.api.CommentApi;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.replytree.replylist.viewmodel.ReplyTreeFetchDataHelper;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ReplyTreeFetchDataHelper implements InterfaceC1512505pI {
    public final FragmentActivity a;
    public final Fragment b;
    public final C1045850dDI c;
    public final C1043750d9u d;
    public CommentRoot<?> e;
    public final LifecycleOwner f;
    public Disposable g;
    public Disposable h;

    public final InterfaceC1044810dBc LIZIZ() {
        C1041120d5f c1041120d5f = InterfaceC1044810dBc.J2;
        LifecycleOwner lifecycleOwner = this.b;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.a;
        }
        c1041120d5f.getClass();
        return C1041120d5f.LIZ(lifecycleOwner);
    }

    public final InterfaceC1043310d9C LIZ() {
        if (C1044770dBY.LIZ) {
            C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
            LifecycleOwner lifecycleOwner = this.b;
            if (lifecycleOwner == null) {
                lifecycleOwner = this.a;
            }
            c1043210d92.getClass();
            return C1043210d92.LIZ(lifecycleOwner);
        }
        C1045850dDI c1045850dDI = this.c;
        if (c1045850dDI != null) {
            return c1045850dDI.d;
        }
        return null;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C1045850dDI c1045850dDI;
        String strLJI;
        long jLongValue;
        String strLJ;
        String insertCids;
        String eventType;
        Integer numValueOf;
        Integer numValueOf2;
        String secUid;
        Aweme awemeLIZIZ;
        Integer num;
        String commentExtra;
        String str;
        Aweme awemeLIZIZ2;
        Aweme awemeLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ;
        User userLIZIZ;
        CommentRoot<?> commentRoot;
        User userLIZIZ2;
        String aid;
        Disposable disposable;
        C1045850dDI c1045850dDI2 = this.c;
        if ((c1045850dDI2 == null || !Intrinsics.areEqual(c1045850dDI2.i, Boolean.FALSE)) && (c1045850dDI = this.c) != null && c1045850dDI.f) {
            c1045850dDI.g = true;
            boolean z = C1044770dBY.LIZ;
            InterfaceC1044810dBc interfaceC1044810dBcLIZIZ = LIZIZ();
            CommentViewDelegate commentViewDelegate = this.d.F;
            if (C1044770dBY.LIZ) {
                if (interfaceC1044810dBcLIZIZ != null) {
                    interfaceC1044810dBcLIZIZ.showLoadMoreLoading();
                }
            } else if (commentViewDelegate != null) {
                commentViewDelegate.showLoadMoreLoading();
            }
            Disposable disposable2 = this.h;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.h) != null) {
                disposable.dispose();
            }
            IRetrofit iRetrofit = CommentApi.LIZ;
            CommentReplyButtonStruct commentReplyButtonStruct = this.c.c;
            Aweme awemeLIZIZ4 = null;
            if (commentReplyButtonStruct != null) {
                strLJI = commentReplyButtonStruct.LJI();
            } else {
                strLJI = null;
            }
            Long l = this.c.h;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            CommentRoot<?> commentRoot2 = this.e;
            if (commentRoot2 != null) {
                Aweme awemeLIZIZ5 = C1052020dNF.LIZIZ(commentRoot2);
                if (awemeLIZIZ5 != null) {
                    aid = awemeLIZIZ5.getAid();
                } else {
                    aid = null;
                }
                strLJ = C1052020dNF.LJ(commentRoot2, aid);
            } else {
                strLJ = null;
            }
            VideoCommentPageParam videoCommentPageParam = this.c.b;
            if (videoCommentPageParam != null) {
                insertCids = videoCommentPageParam.getInsertCids();
            } else {
                insertCids = null;
            }
            VideoCommentPageParam videoCommentPageParam2 = this.c.b;
            if (videoCommentPageParam2 != null) {
                eventType = videoCommentPageParam2.getEventType();
            } else {
                eventType = null;
            }
            int iLIZ = C16EP.LIZ(eventType);
            String strLJI2 = C1006140cBF.LJI();
            CommentRoot<?> commentRoot3 = this.e;
            if (commentRoot3 != null && (userLIZIZ2 = commentRoot3.LIZIZ()) != null) {
                numValueOf = Integer.valueOf(userLIZIZ2.getFollowerCount());
            } else {
                numValueOf = null;
            }
            CommentRoot<?> commentRoot4 = this.e;
            if (commentRoot4 != null && C1052020dNF.LJIILJJIL(commentRoot4) && (commentRoot = this.e) != null && C1052020dNF.LIZIZ(commentRoot) != null) {
                numValueOf2 = Integer.valueOf(C1047100dFJ.LIZLLL(this.e) ? 1 : 0);
            } else {
                numValueOf2 = null;
            }
            CommentRoot<?> commentRoot5 = this.c.a;
            if (commentRoot5 != null && (userLIZIZ = commentRoot5.LIZIZ()) != null) {
                secUid = userLIZIZ.getSecUid();
            } else {
                secUid = null;
            }
            boolean zLJII = C1047100dFJ.LJII(this.c.a);
            CommentRoot<?> commentRoot6 = this.e;
            if (commentRoot6 != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot6);
            } else {
                awemeLIZIZ = null;
            }
            String strLIZ = C1046460dEH.LIZ(awemeLIZIZ);
            if (C1045880dDL.LIZ()) {
                num = 2;
            } else {
                num = null;
            }
            CommentRoot<?> commentRoot7 = this.e;
            if (commentRoot7 != null && (awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRoot7)) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ3)) != null) {
                commentExtra = awemeRawAdLIZIZ.getCommentExtra();
            } else {
                commentExtra = null;
            }
            CommentRoot<?> commentRoot8 = this.e;
            if (commentRoot8 != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot8)) != null) {
                str = awemeLIZIZ2.authenticationToken;
            } else {
                str = null;
            }
            CommentRoot<?> commentRoot9 = this.e;
            if (commentRoot9 != null) {
                awemeLIZIZ4 = C1052020dNF.LIZIZ(commentRoot9);
            }
            CommentApi.LJIIIIZZ(new C1049850dJk(strLJI, jLongValue, strLJ, insertCids, null, iLIZ, strLJI2, numValueOf, numValueOf2, secUid, zLJII ? 1 : 0, strLIZ, num, commentExtra, str, C1045810dDE.LIZ(awemeLIZIZ4), this.e, C1570550qra.LIZ(), this.c.j)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<CommentItemList>() { // from class: X.0dDK
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.a.h = d;
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    String str2;
                    Intrinsics.checkNotNullParameter(e, "e");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ReplyTreeFetchViewModel：load more fail：aid = ");
                    CommentRoot<?> commentRoot10 = this.a.c.a;
                    String cid = null;
                    if (commentRoot10 != null) {
                        str2 = commentRoot10.LIZ;
                    } else {
                        str2 = null;
                    }
                    sb.append(str2);
                    sb.append("first cid = ");
                    Comment comment = this.a.c.j;
                    if (comment != null) {
                        cid = comment.getCid();
                    }
                    sb.append(cid);
                    sb.append("error message = ");
                    sb.append(e);
                    C1053000dOp.LJI(StringBuilderCache.release(sb));
                    ReplyTreeFetchDataHelper replyTreeFetchDataHelper = this.a;
                    replyTreeFetchDataHelper.c.g = false;
                    boolean z2 = C1044770dBY.LIZ;
                    InterfaceC1044810dBc interfaceC1044810dBcLIZIZ2 = replyTreeFetchDataHelper.LIZIZ();
                    CommentViewDelegate commentViewDelegate2 = this.a.d.F;
                    Exception exc = (Exception) e;
                    if (C1044770dBY.LIZ) {
                        if (interfaceC1044810dBcLIZIZ2 != null) {
                            interfaceC1044810dBcLIZIZ2.showLoadMoreError(exc);
                        }
                    } else {
                        if (commentViewDelegate2 == null) {
                            return;
                        }
                        commentViewDelegate2.showLoadMoreError(exc);
                    }
                }

                @Override // io.reactivex.Observer
                public final void onNext(CommentItemList commentItemList) {
                    String str2;
                    String cid;
                    List<? extends Comment> list;
                    AbstractC1045160dCB abstractC1045160dCBTc1;
                    CommentItemList t2 = commentItemList;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ReplyTreeFetchViewModel：load more success：aid = ");
                    CommentRoot<?> commentRoot10 = this.a.c.a;
                    List<Comment> listGz = null;
                    if (commentRoot10 != null) {
                        str2 = commentRoot10.LIZ;
                    } else {
                        str2 = null;
                    }
                    sb.append(str2);
                    sb.append("first cid = ");
                    Comment comment = this.a.c.j;
                    if (comment != null) {
                        cid = comment.getCid();
                    } else {
                        cid = null;
                    }
                    sb.append(cid);
                    C1053000dOp.LJI(StringBuilderCache.release(sb));
                    C1045850dDI c1045850dDI3 = this.a.c;
                    boolean z2 = false;
                    c1045850dDI3.g = false;
                    c1045850dDI3.h = Long.valueOf(t2.cursor);
                    this.a.c.i = Boolean.valueOf(t2.hasMore);
                    C1045310dCQ c1045310dCQ = new C1045310dCQ(8, t2, (List) t2.items, true);
                    InterfaceC1043310d9C interfaceC1043310d9CLIZ = this.a.LIZ();
                    if (interfaceC1043310d9CLIZ != null && (abstractC1045160dCBTc1 = interfaceC1043310d9CLIZ.Tc1()) != null) {
                        abstractC1045160dCBTc1.LIZJ(c1045310dCQ);
                    }
                    boolean z3 = C1044770dBY.LIZ;
                    InterfaceC1044810dBc interfaceC1044810dBcLIZIZ2 = this.a.LIZIZ();
                    ReplyTreeFetchDataHelper replyTreeFetchDataHelper = this.a;
                    CommentViewDelegate commentViewDelegate2 = replyTreeFetchDataHelper.d.F;
                    InterfaceC1043310d9C interfaceC1043310d9CLIZ2 = replyTreeFetchDataHelper.LIZ();
                    if (interfaceC1043310d9CLIZ2 != null) {
                        listGz = interfaceC1043310d9CLIZ2.Gz();
                    }
                    if (Intrinsics.areEqual(this.a.c.i, Boolean.TRUE) && (list = t2.items) != null && (!list.isEmpty())) {
                        z2 = true;
                    }
                    if (C1044770dBY.LIZ) {
                        if (interfaceC1044810dBcLIZIZ2 != null) {
                            interfaceC1044810dBcLIZIZ2.onLoadMoreResult(listGz, z2);
                        }
                    } else if (commentViewDelegate2 != null) {
                        commentViewDelegate2.onLoadMoreResult(listGz, z2);
                    }
                    if (!t2.hasMore) {
                        C1044770dBY.LJIIL(this.a.LIZIZ(), this.a.d.F, true);
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReplyTreeFetchDataHelper(FragmentActivity activity, Fragment fragment, C1045850dDI c1045850dDI) {
        C1043750d9u c1043750d9uLIZIZ;
        Context context;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = fragment;
        this.c = c1045850dDI;
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.d = c1043750d9uLIZIZ;
        activity = fragment != 0 ? fragment : activity;
        this.f = activity;
        c1043750d9uLIZIZ.a.observe(activity, new C510740Jtl(new ALambdaS908S0100000_24(this, 588)));
        if (fragment != 0) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ((FragmentActivity) context);
        if (c1045850dDILIZIZ != null) {
            c1045850dDILIZIZ.o.observe(fragment, new C510740Jtl(new ALambdaS908S0100000_24(this, 589)));
            c1045850dDILIZIZ.p.observe(fragment, new C510740Jtl(new ALambdaS908S0100000_24(this, 590)));
        }
    }
}
