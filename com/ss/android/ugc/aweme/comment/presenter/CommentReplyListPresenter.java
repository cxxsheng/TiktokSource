package com.ss.android.ugc.aweme.comment.presenter;

import X.AbstractC1023460cdB;
import X.AbstractC1045160dCB;
import X.C012S;
import X.C0XH9;
import X.C1006140cBF;
import X.C1042340d7d;
import X.C1043750d9u;
import X.C1043910dAA;
import X.C1044330dAq;
import X.C1044740dBV;
import X.C1044750dBW;
import X.C1045200dCF;
import X.C1045810dDE;
import X.C1045900dDN;
import X.C1045910dDO;
import X.C1045930dDQ;
import X.C1046110dDi;
import X.C1046230dDu;
import X.C1047070dFG;
import X.C1047080dFH;
import X.C1048140dGz;
import X.C1048150dH0;
import X.C1052020dNF;
import X.C1053010dOq;
import X.C1053070dOw;
import X.C1059010dYW;
import X.C1059030dYY;
import X.C1059610dZU;
import X.C1570550qra;
import X.C16EP;
import X.C819590Vyk;
import X.InterfaceC1043310d9C;
import X.InterfaceC1044680dBP;
import X.InterfaceC1045940dDR;
import Y.ACallableS411S0100000_24;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import com.ss.android.ugc.aweme.comment.experiment.CommentReplyListExpandBugSettings;
import com.ss.android.ugc.aweme.comment.experiment.CommentReplyListLoadOptExp;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.model.ReplyRequestType;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentReplyRequestViewedCommentsCountSettings;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS437S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes18.dex */
public final class CommentReplyListPresenter extends BaseListPresenter<C1046110dDi> implements C0XH9<ICommentItem> {
    public InterfaceC1044680dBP a;
    public InterfaceC1045940dDR b;
    public CommentReplyButtonStruct c;
    public InterfaceC1043310d9C d;
    public String e;
    public CommentRoot<?> f;
    public final String g;
    public String h;
    public String i;
    public Integer j;
    public Integer k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f9006m;
    public Long n;
    public Integer o;

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<ICommentItem> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    public final String LJJJLIIL() {
        CommentReplyButtonStruct commentReplyButtonStruct = this.c;
        if (commentReplyButtonStruct != null) {
            Intrinsics.checkNotNull(commentReplyButtonStruct);
            return C1043910dAA.LIZ(commentReplyButtonStruct);
        }
        return "";
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        InterfaceC1045940dDR interfaceC1045940dDR = this.b;
        if (interfaceC1045940dDR != null) {
            interfaceC1045940dDR.LJLIIL(3);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ
    public final void showLoading() {
        InterfaceC1045940dDR interfaceC1045940dDR = this.b;
        if (interfaceC1045940dDR != null) {
            interfaceC1045940dDR.LJLIIL(3);
        }
    }

    public final Long LJJLI() {
        int iLJIL;
        Long l = this.n;
        if (l != null) {
            long jLongValue = l.longValue();
            CommentFetchModel commentFetchModel = (CommentFetchModel) this.mModel;
            if (commentFetchModel != null) {
                iLJIL = commentFetchModel.LJIL();
            } else {
                iLJIL = 0;
            }
            return Long.valueOf(jLongValue - iLJIL);
        }
        return null;
    }

    public final void LJJJJZI() {
        CommentReplyButtonStruct commentReplyButtonStruct;
        int iUu;
        if (this.a != null && (commentReplyButtonStruct = this.c) != null) {
            InterfaceC1043310d9C interfaceC1043310d9C = this.d;
            if (interfaceC1043310d9C != null) {
                iUu = interfaceC1043310d9C.Uu(commentReplyButtonStruct.LJI());
            } else {
                iUu = 0;
            }
            CommentReplyButtonStruct commentReplyButtonStruct2 = this.c;
            Intrinsics.checkNotNull(commentReplyButtonStruct2);
            int iLJIILIIL = commentReplyButtonStruct2.LJIILIIL();
            if (iLJIILIIL >= 0 && iLJIILIIL <= iUu) {
                CommentReplyButtonStruct commentReplyButtonStruct3 = this.c;
                Intrinsics.checkNotNull(commentReplyButtonStruct3);
                String strLIZ = C1043910dAA.LIZ(commentReplyButtonStruct3);
                InterfaceC1043310d9C interfaceC1043310d9C2 = this.d;
                if (interfaceC1043310d9C2 != null) {
                    interfaceC1043310d9C2.v6(new C1044740dBV(strLIZ, iUu));
                }
                InterfaceC1044680dBP interfaceC1044680dBP = this.a;
                Intrinsics.checkNotNull(interfaceC1044680dBP);
                String strLJJJLIIL = LJJJLIIL();
                CommentReplyButtonStruct commentReplyButtonStruct4 = this.c;
                Intrinsics.checkNotNull(commentReplyButtonStruct4);
                interfaceC1044680dBP.LIZ(strLJJJLIIL, CollectionsKt__CollectionsKt.mutableListOf(commentReplyButtonStruct4), true);
            }
        }
    }

    public final void LJJLIL() {
        long jLongValue;
        AbstractC1045160dCB abstractC1045160dCBS50;
        Comment comment;
        Comment commentLJFF;
        C1048150dH0 c1048150dH0 = C1048150dH0.LIZ;
        CommentRoot<?> commentRoot = this.f;
        String cid = null;
        long jLongValue2 = 0;
        long jLIZ = C1048150dH0.LIZ(commentRoot, null, 0L, 6);
        Long lLJJLI = LJJLI();
        if (lLJJLI != null) {
            jLongValue = lLJJLI.longValue();
        } else {
            jLongValue = 0;
        }
        C1048150dH0.LJFF(commentRoot, Long.valueOf(jLIZ - jLongValue));
        InterfaceC1043310d9C interfaceC1043310d9C = this.d;
        if (interfaceC1043310d9C != null && (abstractC1045160dCBS50 = interfaceC1043310d9C.s50()) != null) {
            CommentReplyButtonStruct commentReplyButtonStruct = this.c;
            if (commentReplyButtonStruct != null && (commentLJFF = commentReplyButtonStruct.LJFF()) != null) {
                cid = commentLJFF.getCid();
            }
            C1045200dCF c1045200dCFLJFF = abstractC1045160dCBS50.LJFF(cid);
            if (c1045200dCFLJFF != null && (comment = c1045200dCFLJFF.LIZ) != null) {
                long replyCommentTotal = comment.getReplyCommentTotal();
                Long lLJJLI2 = LJJLI();
                if (lLJJLI2 != null) {
                    jLongValue2 = lLJJLI2.longValue();
                }
                comment.setReplyCommentTotal(replyCommentTotal - jLongValue2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        super.onSuccess();
        CommentFetchModel commentFetchModel = (CommentFetchModel) this.mModel;
        if (commentFetchModel != null) {
            C1059010dYW.LJIIIZ((int) commentFetchModel.j, commentFetchModel.LJJ(), true);
            CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ("reply_comment_list, api request success");
            commentLoggerBuilderLIZIZ.LJ("CommentReplyListPresenter", "onSuccess");
            commentLoggerBuilderLIZIZ.LIZJ(new C1053010dOq(this.f, "comment_list_reply_list", LJJJLIIL()));
            commentLoggerBuilderLIZIZ.LIZIZ(new C1046230dDu(this.f, this.g, LJJJLIIL()));
            commentLoggerBuilderLIZIZ.LIZ("insert_cid", this.e);
            commentLoggerBuilderLIZIZ.LIZLLL();
        }
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        Integer numValueOf;
        int iLJIL;
        GlobalApiKt.ifNotNull(this.c, this.mModel, AFLambdaS437S0000000_24.get$arr$(6));
        Comment commentLJFF = null;
        C1048140dGz.LIZ("comment_list_open_reply_zero_mismatch", null);
        Integer num = this.o;
        if (num != null) {
            int iIntValue = num.intValue();
            CommentFetchModel commentFetchModel = (CommentFetchModel) this.mModel;
            if (commentFetchModel != null) {
                iLJIL = commentFetchModel.LJIL();
            } else {
                iLJIL = 0;
            }
            numValueOf = Integer.valueOf(iIntValue + iLJIL);
        } else {
            numValueOf = null;
        }
        this.o = numValueOf;
        InterfaceC1045940dDR interfaceC1045940dDR = this.b;
        if (interfaceC1045940dDR != null) {
            AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) this.mModel;
            if (abstractC1023460cdB != null && abstractC1023460cdB.isHasMore()) {
                CommentReplyButtonStruct commentReplyButtonStruct = this.c;
                if (commentReplyButtonStruct != null) {
                    commentReplyButtonStruct.LJIILLIIL(1);
                }
                interfaceC1045940dDR.LJLIIL(1);
                return;
            }
            CommentReplyButtonStruct commentReplyButtonStruct2 = this.c;
            if (commentReplyButtonStruct2 != null) {
                commentReplyButtonStruct2.LJIILLIIL(2);
            }
            interfaceC1045940dDR.LJLIIL(2);
            CommentReplyButtonStruct commentReplyButtonStruct3 = this.c;
            if (commentReplyButtonStruct3 != null) {
                commentLJFF = commentReplyButtonStruct3.LJFF();
            }
            LJJLIIIJILLIZJL(commentLJFF, false);
            LJJLIL();
        }
    }

    public final int LJJJLZIJ(int i) {
        int iLJIILIIL;
        if (((Boolean) CommentReplyListExpandBugSettings.LIZ.getValue()).booleanValue()) {
            CommentReplyButtonStruct commentReplyButtonStruct = this.c;
            if (commentReplyButtonStruct != null) {
                iLJIILIIL = commentReplyButtonStruct.LJIILIIL();
            } else {
                iLJIILIIL = 0;
            }
            return RangesKt___RangesKt.coerceAtLeast(i - iLJIILIIL, 1);
        }
        return i;
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C819590Vyk.LJ(AppMonitor.INSTANCE.getCurrentActivity(), e);
        InterfaceC1045940dDR interfaceC1045940dDR = this.b;
        if (interfaceC1045940dDR != null) {
            interfaceC1045940dDR.LJLIIL(0);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C819590Vyk.LJ(AppMonitor.INSTANCE.getCurrentActivity(), e);
        InterfaceC1045940dDR interfaceC1045940dDR = this.b;
        if (interfaceC1045940dDR != null) {
            interfaceC1045940dDR.LJLIIL(1);
        }
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.param.api.CommentFetchReplyApiParam");
        C1045900dDN c1045900dDN = (C1045900dDN) obj;
        if (C1042340d7d.LIZ() && c1045900dDN.LJIL) {
            T t2 = this.mModel;
            if (t2 != 0) {
                return t2.sendRequest(Arrays.copyOf(params, params.length));
            }
            return false;
        }
        return super.sendRequest(Arrays.copyOf(params, params.length));
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        super.onFailed(exc);
        C1059010dYW.LJIIIIZZ(true, exc);
        CommentLoggerBuilder commentLoggerBuilderLIZ = C1053070dOw.LIZ("reply_comment_list, api request failed");
        commentLoggerBuilderLIZ.LJ("CommentReplyListPresenter", "onFailed");
        commentLoggerBuilderLIZ.LIZJ(new C1053010dOq(this.f, "comment_list_reply_list", LJJJLIIL()));
        commentLoggerBuilderLIZ.LIZIZ(new C1046230dDu(this.f, this.g, LJJJLIIL()));
        commentLoggerBuilderLIZ.LIZ("insert_cid", this.e);
        commentLoggerBuilderLIZ.LJI = exc;
        commentLoggerBuilderLIZ.LIZLLL();
    }

    public final void LJJLIIIIJ(int i) {
        int iUu;
        Integer numValueOf;
        Integer value;
        ReplyRequestType replyRequestTypeLJIIIIZZ;
        String strLJI;
        InterfaceC1043310d9C interfaceC1043310d9C = this.d;
        if (interfaceC1043310d9C != null) {
            CommentReplyButtonStruct commentReplyButtonStruct = this.c;
            if (commentReplyButtonStruct != null) {
                strLJI = commentReplyButtonStruct.LJI();
            } else {
                strLJI = "";
            }
            iUu = interfaceC1043310d9C.Uu(strLJI);
        } else {
            iUu = 0;
        }
        CommentReplyButtonStruct commentReplyButtonStruct2 = this.c;
        Comment commentLJFF = null;
        if (commentReplyButtonStruct2 != null) {
            numValueOf = Integer.valueOf(commentReplyButtonStruct2.LJ());
        } else {
            numValueOf = null;
        }
        CommentReplyButtonStruct commentReplyButtonStruct3 = this.c;
        Intrinsics.checkNotNull(commentReplyButtonStruct3);
        String strLIZ = C1043910dAA.LIZ(commentReplyButtonStruct3);
        InterfaceC1043310d9C interfaceC1043310d9C2 = this.d;
        if (interfaceC1043310d9C2 != null) {
            interfaceC1043310d9C2.v6(new C1044750dBW(strLIZ, i));
        }
        CommentReplyButtonStruct commentReplyButtonStruct4 = this.c;
        if (commentReplyButtonStruct4 != null && (replyRequestTypeLJIIIIZZ = commentReplyButtonStruct4.LJIIIIZZ()) != null) {
            value = replyRequestTypeLJIIIIZZ.getValue();
        } else {
            value = null;
        }
        String strValueOf = String.valueOf(value);
        C1059030dYY c1059030dYYLJ = C1059010dYW.LJ(true);
        if (c1059030dYYLJ != null) {
            c1059030dYYLJ.LJIILLIIL = true;
            c1059030dYYLJ.LJIIZILJ = strValueOf;
        }
        C1059010dYW.LIZ(true);
        C1059010dYW.LJIIIZ(i, -1L, true);
        InterfaceC1044680dBP interfaceC1044680dBP = this.a;
        if (interfaceC1044680dBP != null) {
            String strLJJJLIIL = LJJJLIIL();
            CommentReplyButtonStruct commentReplyButtonStruct5 = this.c;
            if (commentReplyButtonStruct5 != null) {
                commentLJFF = commentReplyButtonStruct5.LJFF();
            }
            CommentReplyButtonStruct commentReplyButtonStruct6 = this.c;
            Intrinsics.checkNotNull(commentReplyButtonStruct6);
            interfaceC1044680dBP.LIZIZ(strLJJJLIIL, commentLJFF, CollectionsKt__CollectionsKt.mutableListOf(commentReplyButtonStruct6), true, numValueOf);
        }
        if (this.b != null) {
            CommentReplyButtonStruct commentReplyButtonStruct7 = this.c;
            Intrinsics.checkNotNull(commentReplyButtonStruct7);
            if (commentReplyButtonStruct7.LJ() >= iUu) {
                CommentReplyButtonStruct commentReplyButtonStruct8 = this.c;
                Intrinsics.checkNotNull(commentReplyButtonStruct8);
                if (!commentReplyButtonStruct8.LJIILJJIL()) {
                    InterfaceC1045940dDR interfaceC1045940dDR = this.b;
                    Intrinsics.checkNotNull(interfaceC1045940dDR);
                    interfaceC1045940dDR.LJLIIL(2);
                    LJJLIIIJ(false);
                    return;
                }
            }
            InterfaceC1045940dDR interfaceC1045940dDR2 = this.b;
            Intrinsics.checkNotNull(interfaceC1045940dDR2);
            interfaceC1045940dDR2.LJLIIL(1);
        }
    }

    public final void LJJLIIIJ(boolean z) {
        InterfaceC1043310d9C interfaceC1043310d9C;
        AbstractC1045160dCB abstractC1045160dCBS50;
        int iLJIILJJIL;
        InterfaceC1043310d9C interfaceC1043310d9C2;
        CommentListVMData commentListVMDataFx;
        int iLJIIIZ;
        long jLIZ;
        Boolean boolValueOf;
        CommentListVMData commentListVMDataFx2;
        CommentListVMData commentListVMDataFx3;
        VideoCommentPageParam videoCommentPageParamLJII;
        CommentListVMData commentListVMDataFx4;
        C1043750d9u c1043750d9u;
        CommentListVMData commentListVMDataFx5;
        AbstractC1045160dCB abstractC1045160dCBS502;
        CommentListVMData commentListVMDataFx6;
        boolean z2;
        InterfaceC1043310d9C interfaceC1043310d9C3;
        InterfaceC1043310d9C interfaceC1043310d9C4;
        CommentListVMData commentListVMDataFx7;
        C1043750d9u c1043750d9u2;
        Integer num;
        CommentListVMData commentListVMDataFx8;
        C1043750d9u c1043750d9u3;
        Integer num2;
        boolean z3 = true;
        if (C012S.LIZ == 1 && (interfaceC1043310d9C = this.d) != null && (abstractC1045160dCBS50 = interfaceC1043310d9C.s50()) != null && (iLJIILJJIL = abstractC1045160dCBS50.LJIILJJIL()) <= 40 && (interfaceC1043310d9C2 = this.d) != null && (commentListVMDataFx = interfaceC1043310d9C2.Fx()) != null && commentListVMDataFx.LIZJ) {
            InterfaceC1043310d9C interfaceC1043310d9C5 = this.d;
            if (interfaceC1043310d9C5 != null && (commentListVMDataFx6 = interfaceC1043310d9C5.Fx()) != null) {
                if (z || (((interfaceC1043310d9C3 = this.d) != null && (commentListVMDataFx8 = interfaceC1043310d9C3.Fx()) != null && (c1043750d9u3 = commentListVMDataFx8.LJIILL) != null && (num2 = c1043750d9u3.Z) != null && num2.intValue() == 0) || ((interfaceC1043310d9C4 = this.d) != null && (commentListVMDataFx7 = interfaceC1043310d9C4.Fx()) != null && (c1043750d9u2 = commentListVMDataFx7.LJIILL) != null && (num = c1043750d9u2.Z) != null && num.intValue() == 2))) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                commentListVMDataFx6.LIZIZ = z2;
            }
            InterfaceC1043310d9C interfaceC1043310d9C6 = this.d;
            if (interfaceC1043310d9C6 != null && interfaceC1043310d9C6.JY()) {
                InterfaceC1043310d9C interfaceC1043310d9C7 = this.d;
                if (interfaceC1043310d9C7 != null && (abstractC1045160dCBS502 = interfaceC1043310d9C7.s50()) != null) {
                    iLJIIIZ = abstractC1045160dCBS502.LJIIIZ();
                } else {
                    iLJIIIZ = -1;
                }
                CommentRoot<?> commentRoot = this.f;
                String str = this.g;
                if (commentRoot != null) {
                    jLIZ = CommentRoot.LIZ(commentRoot);
                } else {
                    jLIZ = -1;
                }
                long j = iLJIIIZ;
                InterfaceC1043310d9C interfaceC1043310d9C8 = this.d;
                Boolean boolValueOf2 = null;
                if (interfaceC1043310d9C8 != null && (commentListVMDataFx5 = interfaceC1043310d9C8.Fx()) != null) {
                    boolValueOf = Boolean.valueOf(commentListVMDataFx5.LIZLLL);
                } else {
                    boolValueOf = null;
                }
                Integer numValueOf = Integer.valueOf(iLJIILJJIL);
                InterfaceC1043310d9C interfaceC1043310d9C9 = this.d;
                if (interfaceC1043310d9C9 == null || (commentListVMDataFx4 = interfaceC1043310d9C9.Fx()) == null || (c1043750d9u = commentListVMDataFx4.LJIILL) == null || c1043750d9u.Z == null) {
                    z3 = false;
                }
                Boolean boolValueOf3 = Boolean.valueOf(z3);
                InterfaceC1043310d9C interfaceC1043310d9C10 = this.d;
                if (interfaceC1043310d9C10 != null && (commentListVMDataFx3 = interfaceC1043310d9C10.Fx()) != null && (videoCommentPageParamLJII = commentListVMDataFx3.LJII()) != null) {
                    boolValueOf2 = Boolean.valueOf(videoCommentPageParamLJII.isSlidesDetail());
                }
                C1047080dFH.LIZIZ(new C1047070dFG("total_comment_count", commentRoot, str, jLIZ, j, boolValueOf, numValueOf, boolValueOf3, boolValueOf2));
                InterfaceC1043310d9C interfaceC1043310d9C11 = this.d;
                if (interfaceC1043310d9C11 != null && (commentListVMDataFx2 = interfaceC1043310d9C11.Fx()) != null) {
                    commentListVMDataFx2.LIZJ = false;
                }
            }
        }
    }

    public CommentReplyListPresenter(String itemId, String eventType) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        bindModel(new C1046110dDi());
        LJJ(this);
        this.g = eventType;
    }

    public final String LJJJLL(int i, String str) {
        boolean z;
        InterfaceC1043310d9C interfaceC1043310d9C;
        List<Comment> listQH;
        List listTakeLast;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (interfaceC1043310d9C = this.d) != null && (listQH = interfaceC1043310d9C.QH(str)) != null && (listTakeLast = CollectionsKt___CollectionsKt.takeLast(listQH, i)) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTakeLast, 10));
            Iterator it = listTakeLast.iterator();
            while (it.hasNext()) {
                arrayList.add(((Comment) it.next()).getCid());
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            if (strJoinToString$default != null) {
                return strJoinToString$default;
            }
        }
        return "";
    }

    public final void LJJLIIIJLLLLLLLZ(CommentReplyButtonStruct commentReplyButtonStruct, InterfaceC1045940dDR interfaceC1045940dDR) {
        CommentReplyButtonStruct commentReplyButtonStruct2;
        int iUu;
        this.c = commentReplyButtonStruct;
        this.b = interfaceC1045940dDR;
        if (commentReplyButtonStruct != null && commentReplyButtonStruct.LIZIZ() == 2) {
            LJJJJZI();
        } else if (this.a != null && (commentReplyButtonStruct2 = this.c) != null) {
            InterfaceC1043310d9C interfaceC1043310d9C = this.d;
            if (interfaceC1043310d9C != null) {
                iUu = interfaceC1043310d9C.Uu(commentReplyButtonStruct2.LJI());
            } else {
                iUu = 0;
            }
            CommentReplyButtonStruct commentReplyButtonStruct3 = this.c;
            Intrinsics.checkNotNull(commentReplyButtonStruct3);
            int iLJIILIIL = commentReplyButtonStruct3.LJIILIIL();
            if (iLJIILIIL >= 0 && iLJIILIIL <= iUu) {
                CommentReplyButtonStruct commentReplyButtonStruct4 = this.c;
                Intrinsics.checkNotNull(commentReplyButtonStruct4);
                String strLIZ = C1043910dAA.LIZ(commentReplyButtonStruct4);
                InterfaceC1043310d9C interfaceC1043310d9C2 = this.d;
                if (interfaceC1043310d9C2 != null) {
                    CommentReplyButtonStruct commentReplyButtonStruct5 = this.c;
                    Intrinsics.checkNotNull(commentReplyButtonStruct5);
                    interfaceC1043310d9C2.v6(new C1044740dBV(strLIZ, RangesKt___RangesKt.coerceAtMost(commentReplyButtonStruct5.LJ(), iUu)));
                }
                InterfaceC1044680dBP interfaceC1044680dBP = this.a;
                Intrinsics.checkNotNull(interfaceC1044680dBP);
                String strLJJJLIIL = LJJJLIIL();
                CommentReplyButtonStruct commentReplyButtonStruct6 = this.c;
                Intrinsics.checkNotNull(commentReplyButtonStruct6);
                interfaceC1044680dBP.LIZ(strLJJJLIIL, CollectionsKt__CollectionsKt.mutableListOf(commentReplyButtonStruct6), false);
            }
        }
        InterfaceC1045940dDR interfaceC1045940dDR2 = this.b;
        if (interfaceC1045940dDR2 != null) {
            interfaceC1045940dDR2.LJLIIL(0);
        }
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<ICommentItem> list, boolean z) {
        Integer numValueOf;
        int iLJIL;
        Comment commentLJFF;
        Intrinsics.checkNotNullParameter(list, "list");
        T t2 = this.mModel;
        Intrinsics.checkNotNull(t2);
        boolean zIsHasMore = ((AbstractC1023460cdB) t2).isHasMore();
        Comment commentLJFF2 = null;
        if (list.size() == 0) {
            C1048140dGz.LIZ("comment_list_open_reply_zero_mismatch", null);
        }
        InterfaceC1044680dBP interfaceC1044680dBP = this.a;
        if (interfaceC1044680dBP != null) {
            String strLJJJLIIL = LJJJLIIL();
            CommentReplyButtonStruct commentReplyButtonStruct = this.c;
            if (commentReplyButtonStruct != null) {
                commentLJFF = commentReplyButtonStruct.LJFF();
            } else {
                commentLJFF = null;
            }
            interfaceC1044680dBP.LIZIZ(strLJJJLIIL, commentLJFF, list, false, null);
        }
        Integer num = this.o;
        if (num != null) {
            int iIntValue = num.intValue();
            CommentFetchModel commentFetchModel = (CommentFetchModel) this.mModel;
            if (commentFetchModel != null) {
                iLJIL = commentFetchModel.LJIL();
            } else {
                iLJIL = 0;
            }
            numValueOf = Integer.valueOf(iIntValue + iLJIL);
        } else {
            numValueOf = null;
        }
        this.o = numValueOf;
        InterfaceC1045940dDR interfaceC1045940dDR = this.b;
        if (interfaceC1045940dDR != null) {
            if (zIsHasMore) {
                CommentReplyButtonStruct commentReplyButtonStruct2 = this.c;
                if (commentReplyButtonStruct2 != null) {
                    commentReplyButtonStruct2.LJIILLIIL(1);
                }
                interfaceC1045940dDR.LJLIIL(1);
                return;
            }
            CommentReplyButtonStruct commentReplyButtonStruct3 = this.c;
            if (commentReplyButtonStruct3 != null) {
                commentReplyButtonStruct3.LJIILLIIL(2);
            }
            interfaceC1045940dDR.LJLIIL(2);
            CommentReplyButtonStruct commentReplyButtonStruct4 = this.c;
            if (commentReplyButtonStruct4 != null) {
                commentLJFF2 = commentReplyButtonStruct4.LJFF();
            }
            LJJLIIIJILLIZJL(commentLJFF2, zIsHasMore);
            LJJLIL();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0077 A[PHI: r3
      0x0077: PHI (r3v1 long) = (r3v0 long), (r3v3 long) binds: [B:25:0x004e, B:30:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0082 A[PHI: r9
      0x0082: PHI (r9v1 long) = (r9v0 long), (r9v3 long) binds: [B:40:0x007f, B:17:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJILLIZJL(com.ss.android.ugc.aweme.comment.model.Comment r15, boolean r16) {
        /*
            r14 = this;
            int r1 = X.C012S.LIZ
            r0 = 1
            if (r1 != r0) goto L87
            if (r15 != 0) goto L8
            return
        L8:
            X.0d9C r0 = r14.d
            r13 = 0
            if (r0 == 0) goto L85
            X.0dCB r1 = r0.s50()
            if (r1 == 0) goto L85
            java.lang.String r0 = r15.getCid()
            X.0dCF r1 = r1.LJFF(r0)
        L1b:
            X.0dFG r5 = new X.0dFG
            java.lang.String r6 = "reply_comment_count"
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r7 = r14.f
            java.lang.String r8 = r14.g
            r3 = -1
            if (r1 == 0) goto L7d
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r1.LIZ
            if (r0 == 0) goto L7d
            long r9 = r0.getReplyCommentTotal()
        L2f:
            java.util.List<com.ss.android.ugc.aweme.comment.model.Comment> r0 = r1.LIZIZ
            if (r0 == 0) goto L82
            int r0 = r0.size()
            long r11 = (long) r0
        L38:
            X.0d9C r0 = r14.d
            if (r0 == 0) goto L48
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData r0 = r0.Fx()
            if (r0 == 0) goto L48
            boolean r0 = r0.LIZLLL
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r0)
        L48:
            r5.<init>(r6, r7, r8, r9, r11, r13)
            X.C1047080dFH.LIZIZ(r5)
            if (r1 == 0) goto L77
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r1.LIZ
            if (r0 == 0) goto L58
            long r3 = r0.getReplyCommentTotal()
        L58:
            java.util.List<com.ss.android.ugc.aweme.comment.model.Comment> r0 = r1.LIZIZ
            if (r0 == 0) goto L77
            int r0 = r0.size()
            long r0 = (long) r0
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L65:
            boolean r0 = r1 instanceof java.lang.Long
            if (r0 == 0) goto L76
            long r1 = r1.longValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L76
            r0 = r16
            r14.LJJLIIIJ(r0)
        L76:
            return
        L77:
            r0 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            goto L65
        L7d:
            r9 = -1
            if (r1 == 0) goto L82
            goto L2f
        L82:
            r11 = -1
            goto L38
        L85:
            r1 = r13
            goto L1b
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.presenter.CommentReplyListPresenter.LJJLIIIJILLIZJL(com.ss.android.ugc.aweme.comment.model.Comment, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0078, code lost:
    
        if (r10 < r5) goto L33;
     */
    @Override // X.C0XH9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRefreshResult(java.util.List<com.ss.android.ugc.aweme.comment.api.ICommentItem> r13, boolean r14) {
        /*
            r12 = this;
            java.lang.String r0 = "list"
            r9 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.0d9C r1 = r12.d
            r10 = 0
            if (r1 == 0) goto L8e
            com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct r0 = r12.c
            if (r0 == 0) goto L8b
            java.lang.String r0 = r0.LJI()
        L13:
            int r5 = r1.Uu(r0)
        L17:
            T extends X.0G80 r0 = r12.mModel
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.0cdB r0 = (X.AbstractC1023460cdB) r0
            boolean r2 = r0.isHasMore()
            int r0 = r9.size()
            r11 = 0
            if (r0 != 0) goto L2e
            java.lang.String r0 = "comment_list_open_reply_zero_mismatch"
            X.C1048140dGz.LIZ(r0, r11)
        L2e:
            X.0dBP r6 = r12.a
            if (r6 == 0) goto L41
            java.lang.String r7 = r12.LJJJLIIL()
            com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct r0 = r12.c
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.comment.model.Comment r8 = r0.LJFF()
        L3e:
            r6.LIZIZ(r7, r8, r9, r10, r11)
        L41:
            java.lang.Integer r0 = r12.o
            if (r0 == 0) goto L87
            int r1 = r0.intValue()
            T extends X.0G80 r0 = r12.mModel
            com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel r0 = (com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel) r0
            if (r0 == 0) goto L85
            int r0 = r0.LJIL()
        L53:
            int r1 = r1 + r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
        L58:
            r12.o = r0
            X.0dDR r4 = r12.b
            if (r4 == 0) goto L84
            r3 = 1
            if (r2 != 0) goto L7a
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.comment.experiment.CommentReplyListLoadOptExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 3
            if (r1 == r0) goto L90
            com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct r0 = r12.c
            if (r0 == 0) goto L78
            int r10 = r0.LJ()
        L78:
            if (r10 >= r5) goto L90
        L7a:
            com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct r0 = r12.c
            if (r0 == 0) goto L81
            r0.LJIILLIIL(r3)
        L81:
            r4.LJLIIL(r3)
        L84:
            return
        L85:
            r0 = 0
            goto L53
        L87:
            r0 = r11
            goto L58
        L89:
            r8 = r11
            goto L3e
        L8b:
            java.lang.String r0 = ""
            goto L13
        L8e:
            r5 = 0
            goto L17
        L90:
            com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct r1 = r12.c
            r0 = 2
            if (r1 == 0) goto L98
            r1.LJIILLIIL(r0)
        L98:
            r4.LJLIIL(r0)
            com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct r0 = r12.c
            if (r0 == 0) goto La3
            com.ss.android.ugc.aweme.comment.model.Comment r11 = r0.LJFF()
        La3:
            r12.LJJLIIIJILLIZJL(r11, r2)
            r12.LJJLIL()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.presenter.CommentReplyListPresenter.onRefreshResult(java.util.List, boolean):void");
    }

    public final void LJJLIIJ(CommentReplyButtonStruct commentReplyButtonStruct, ReplyRequestType replyRequestType) {
        int iIntValue;
        int i;
        String strLJIIL;
        String commentExtra;
        boolean z;
        Long lValueOf;
        List<Comment> listFc0;
        AwemeRawAd awemeRawAdLIZIZ;
        String str = this.e;
        InterfaceC1043310d9C interfaceC1043310d9C = this.d;
        String str2 = "";
        if (interfaceC1043310d9C != null && str != null) {
            Intrinsics.checkNotNull(str);
            if (!interfaceC1043310d9C.Bt(str, commentReplyButtonStruct.LJI())) {
                str = "";
            }
        }
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(this.f);
        Lazy lazy = CommentReplyListLoadOptExp.LIZ;
        if (((Number) lazy.getValue()).intValue() != 3) {
            iIntValue = ((Number) lazy.getValue()).intValue();
        } else {
            iIntValue = 3;
        }
        int iLJIILIIL = commentReplyButtonStruct.LJIILIIL();
        if (iIntValue <= iLJIILIIL && commentReplyButtonStruct.LJIIJ() == 0) {
            iIntValue += iLJIILIIL;
        }
        if (C1059610dZU.LIZIZ(awemeLIZIZ) && C1059610dZU.LIZ()) {
            i = 1;
        } else {
            i = 0;
        }
        C1045910dDO c1045910dDO = new C1045910dDO();
        c1045910dDO.LJII = commentReplyButtonStruct.LJI();
        Integer num = this.f9006m;
        if (num != null && num.intValue() == 3) {
            strLJIIL = "";
        } else {
            strLJIIL = commentReplyButtonStruct.LJIIL();
        }
        c1045910dDO.LJIIJ = strLJIIL;
        c1045910dDO.LJIIIIZZ = Long.valueOf(commentReplyButtonStruct.LIZLLL());
        c1045910dDO.LJIIIZ = Integer.valueOf(iIntValue);
        c1045910dDO.LIZ = this.f;
        c1045910dDO.LJI = str;
        c1045910dDO.LIZIZ = C16EP.LIZ(this.g);
        c1045910dDO.LIZJ = C1006140cBF.LJI();
        c1045910dDO.LJIIJJI = this.j;
        c1045910dDO.LJIIL = this.k;
        c1045910dDO.LJIILIIL = this.h;
        c1045910dDO.LJFF = this.l ? 1 : 0;
        c1045910dDO.LIZLLL = this.i;
        c1045910dDO.LJ = this.f9006m;
        Integer numValueOf = null;
        c1045910dDO.LJIILJJIL = null;
        if (awemeLIZIZ != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ)) != null) {
            commentExtra = awemeRawAdLIZIZ.getCommentExtra();
        } else {
            commentExtra = null;
        }
        c1045910dDO.LJIILL = commentExtra;
        c1045910dDO.LJIILLIIL = commentReplyButtonStruct.LJII();
        c1045910dDO.LJIIZILJ = LJJJLL(((Number) CommentReplyRequestViewedCommentsCountSettings.LIZ.getValue()).intValue(), commentReplyButtonStruct.LJI());
        c1045910dDO.LJIJ = C1045810dDE.LIZ(awemeLIZIZ);
        c1045910dDO.LJJI = commentReplyButtonStruct.LJFF();
        c1045910dDO.LJIJI = i;
        c1045910dDO.LJIJJ = C1570550qra.LIZ();
        if (replyRequestType == ReplyRequestType.PRE_LOAD) {
            z = true;
        } else {
            z = false;
        }
        c1045910dDO.LJIJJLI = z;
        c1045910dDO.LJJ = replyRequestType.getValue();
        Comment commentLJFF = commentReplyButtonStruct.LJFF();
        if (commentLJFF != null) {
            lValueOf = Long.valueOf(commentLJFF.getReplyCommentTotal());
        } else {
            lValueOf = null;
        }
        InterfaceC1043310d9C interfaceC1043310d9C2 = this.d;
        if (interfaceC1043310d9C2 != null && (listFc0 = interfaceC1043310d9C2.Fc0()) != null) {
            numValueOf = Integer.valueOf(CollectionsKt___CollectionsKt.indexOf((List<? extends Comment>) listFc0, commentReplyButtonStruct.LJFF()));
        }
        c1045910dDO.LJIL = new C1045930dDQ(lValueOf, numValueOf, Integer.valueOf(commentReplyButtonStruct.LJ()));
        C1045900dDN c1045900dDN = new C1045900dDN(c1045910dDO);
        ReplyRequestType replyRequestType2 = ReplyRequestType.EARLY_TOUCH;
        if (replyRequestType == replyRequestType2) {
            Task<CommentItemList> taskCall = Task.call(new ACallableS411S0100000_24(c1045900dDN, 3), ThreadPoolHelper.getIOExecutor());
            Map<String, Task<CommentItemList>> map = C1044330dAq.LIZ;
            String str3 = c1045900dDN.LIZIZ;
            if (str3 != null) {
                str2 = str3;
            }
            map.put(str2, taskCall);
            commentReplyButtonStruct.LJIL(replyRequestType2);
            return;
        }
        C1059010dYW.LIZ(true);
        sendRequest(1, c1045900dDN);
    }

    public final boolean LJJLIIIJJI(int i, boolean z, CommentReplyButtonStruct commentReplyButtonStruct) {
        int iUu;
        if (commentReplyButtonStruct == null) {
            return true;
        }
        InterfaceC1043310d9C interfaceC1043310d9C = this.d;
        if (interfaceC1043310d9C != null) {
            iUu = interfaceC1043310d9C.Uu(commentReplyButtonStruct.LJI());
        } else {
            iUu = 0;
        }
        if (commentReplyButtonStruct.LJ() >= iUu) {
            return true;
        }
        if (((Number) CommentReplyListLoadOptExp.LIZ.getValue()).intValue() != 3) {
            if (!z || iUu - commentReplyButtonStruct.LJ() > 0) {
                return false;
            }
            if (!commentReplyButtonStruct.LJIILJJIL() && commentReplyButtonStruct.LJ() + i > iUu) {
                return true;
            }
        } else if (z) {
            if (!commentReplyButtonStruct.LJIILJJIL()) {
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJLJLI(com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct r40, X.InterfaceC1045940dDR r41, androidx.fragment.app.FragmentActivity r42, boolean r43, androidx.recyclerview.widget.RecyclerView r44) {
        /*
            Method dump skipped, instructions count: 933
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.presenter.CommentReplyListPresenter.LJJLIIIJLJLI(com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct, X.0dDR, androidx.fragment.app.FragmentActivity, boolean, androidx.recyclerview.widget.RecyclerView):void");
    }
}
