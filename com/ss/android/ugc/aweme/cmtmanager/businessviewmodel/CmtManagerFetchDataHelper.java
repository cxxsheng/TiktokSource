package com.ss.android.ugc.aweme.cmtmanager.businessviewmodel;

import X.C1037980d0b;
import X.C1041120d5f;
import X.C1043750d9u;
import X.C1044630dBK;
import X.C1044770dBY;
import X.C1045350dCU;
import X.C1045810dDE;
import X.C1046590dEU;
import X.C1046950dF4;
import X.C16EP;
import X.C508300Jpp;
import X.InterfaceC1044680dBP;
import X.InterfaceC1044810dBc;
import X.InterfaceC1046060dDd;
import X.InterfaceC1512505pI;
import Y.AObjectS162S0100000_24;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.cmtmanager.businessviewmodel.CmtManagerFetchDataHelper;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.cmtmanager.utils.CmtPageType;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.model.CmtManagerListResp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentLabel;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.presenter.CommentReplyListPresenter;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CmtManagerFetchDataHelper implements InterfaceC1512505pI {
    public final FragmentActivity a;
    public final Fragment b;
    public final CmtModel c;
    public final C1043750d9u d;
    public CommentRoot<?> e;
    public VideoCommentPageParam f;
    public final LifecycleOwner g;
    public boolean h;
    public final C1044630dBK i;
    public CommentReplyListPresenter j;

    public final VideoCommentPageParam LIZJ() {
        VideoCommentPageParam videoCommentPageParam = this.f;
        if (videoCommentPageParam == null) {
            return this.d.b.getValue();
        }
        return videoCommentPageParam;
    }

    public final InterfaceC1044810dBc LIZLLL() {
        C1041120d5f c1041120d5f = InterfaceC1044810dBc.J2;
        LifecycleOwner lifecycleOwner = this.b;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.a;
        }
        c1041120d5f.getClass();
        return C1041120d5f.LIZ(lifecycleOwner);
    }

    public final String LIZIZ() {
        Map<String, C1046950dF4> map;
        Collection collectionValues;
        List listFilterNotNull;
        CmtModel cmtModel = this.c;
        if (cmtModel != null && (map = cmtModel.j) != null && (collectionValues = ((LinkedHashMap) map).values()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(collectionValues)) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
            Iterator it = listFilterNotNull.iterator();
            while (it.hasNext()) {
                arrayList.add(((C1046950dF4) it.next()).LIZIZ());
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            if (strJoinToString$default != null) {
                return strJoinToString$default;
            }
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.comment.presenter.CommentReplyListPresenter LIZ() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.comment.presenter.CommentReplyListPresenter r2 = r5.j
            if (r2 != 0) goto La8
            com.ss.android.ugc.aweme.comment.presenter.CommentReplyListPresenter r2 = new com.ss.android.ugc.aweme.comment.presenter.CommentReplyListPresenter
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r5.LIZJ()
            r4 = 0
            if (r0 == 0) goto Lb8
            java.lang.String r3 = r0.getGroupId()
        L11:
            java.lang.String r1 = ""
            if (r3 != 0) goto L16
            r3 = r1
        L16:
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r5.LIZJ()
            if (r0 == 0) goto L23
            java.lang.String r0 = r0.getEventType()
            if (r0 == 0) goto L23
            r1 = r0
        L23:
            r2.<init>(r3, r1)
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r5.e
            if (r0 == 0) goto Lb6
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.LIZIZ()
            if (r0 == 0) goto Lb6
            int r0 = r0.getFollowerCount()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L38:
            r2.j = r0
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r5.e
            boolean r0 = X.C1047100dFJ.LIZLLL(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.k = r0
            boolean r0 = X.C1044770dBY.LIZ
            if (r0 == 0) goto Lad
            X.0d92 r1 = X.InterfaceC1043310d9C.F2
            androidx.fragment.app.Fragment r0 = r5.b
            if (r0 != 0) goto L52
            androidx.fragment.app.FragmentActivity r0 = r5.a
        L52:
            r1.getClass()
            X.0d9C r1 = X.C1043210d92.LIZ(r0)
        L59:
            if (r1 == 0) goto L67
            r2.d = r1
            X.0G80 r0 = r2.getModel()
            com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel r0 = (com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel) r0
            if (r0 == 0) goto L67
            r0.f = r1
        L67:
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r5.e
            r2.f = r0
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r5.LIZJ()
            if (r0 == 0) goto Lab
            java.lang.String r0 = r0.getInsertCids()
        L75:
            r2.e = r0
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r5.e
            if (r0 == 0) goto La9
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.LIZIZ()
            if (r0 == 0) goto La9
            java.lang.String r0 = r0.getSecUid()
        L85:
            r2.h = r0
            X.0dBK r1 = r5.i
            java.lang.String r0 = "commentReplyListView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.a = r1
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r5.e
            boolean r0 = X.C1047100dFJ.LJII(r0)
            r2.l = r0
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r5.e
            if (r0 == 0) goto La0
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = X.C1052020dNF.LIZIZ(r0)
        La0:
            java.lang.String r0 = X.C1046460dEH.LIZ(r4)
            r2.i = r0
            r5.j = r2
        La8:
            return r2
        La9:
            r0 = r4
            goto L85
        Lab:
            r0 = r4
            goto L75
        Lad:
            X.0d9u r0 = r5.d
            com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate r0 = r0.F
            if (r0 == 0) goto L67
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel r1 = r0.d
            goto L59
        Lb6:
            r0 = r4
            goto L38
        Lb8:
            r3 = r4
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.cmtmanager.businessviewmodel.CmtManagerFetchDataHelper.LIZ():com.ss.android.ugc.aweme.comment.presenter.CommentReplyListPresenter");
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        CmtPageType cmtPageType;
        CmtPageType cmtPageType2;
        String cid;
        String aid;
        String str;
        String eventType;
        C1045350dCU c1045350dCUZk1;
        C1045350dCU c1045350dCUZk12;
        CmtModel cmtModel = this.c;
        int iIntValue = 0;
        if (cmtModel != null && (c1045350dCUZk12 = cmtModel.Zk1()) != null && Intrinsics.areEqual(c1045350dCUZk12.LIZJ, Boolean.FALSE)) {
            return;
        }
        boolean z = C1044770dBY.LIZ;
        InterfaceC1044810dBc interfaceC1044810dBcLIZLLL = LIZLLL();
        CommentViewDelegate commentViewDelegate = this.d.F;
        if (C1044770dBY.LIZ) {
            if (interfaceC1044810dBcLIZLLL != null) {
                interfaceC1044810dBcLIZLLL.showLoadMoreLoading();
            }
        } else if (commentViewDelegate != null) {
            commentViewDelegate.showLoadMoreLoading();
        }
        CmtModel cmtModel2 = this.c;
        if (cmtModel2 != null && (c1045350dCUZk1 = cmtModel2.Zk1()) != null) {
            c1045350dCUZk1.LIZLLL = Boolean.TRUE;
        }
        InterfaceC1046060dDd interfaceC1046060dDd = new InterfaceC1046060dDd() { // from class: X.0dD1
            @Override // X.InterfaceC1046060dDd
            public final void onFail(Object obj) {
                C1045350dCU c1045350dCUZk13;
                CmtModel cmtModel3 = this.LIZ.c;
                if (cmtModel3 != null && (c1045350dCUZk13 = cmtModel3.Zk1()) != null) {
                    c1045350dCUZk13.LIZLLL = Boolean.FALSE;
                }
                boolean z2 = C1044770dBY.LIZ;
                InterfaceC1044810dBc interfaceC1044810dBcLIZLLL2 = this.LIZ.LIZLLL();
                CommentViewDelegate commentViewDelegate2 = this.LIZ.d.F;
                Exception exc = (Exception) obj;
                if (C1044770dBY.LIZ) {
                    if (interfaceC1044810dBcLIZLLL2 != null) {
                        interfaceC1044810dBcLIZLLL2.showLoadMoreError(exc);
                    }
                } else {
                    if (commentViewDelegate2 == null) {
                        return;
                    }
                    commentViewDelegate2.showLoadMoreError(exc);
                }
            }

            @Override // X.InterfaceC1046060dDd
            public final void onSuccess(Object obj) {
                C1045350dCU c1045350dCUZk13;
                List<Comment> items;
                C1045350dCU c1045350dCUZk14;
                CommentListRecyclerViewModel commentListRecyclerViewModel;
                C1046170dDo c1046170dDo;
                MutableLiveData<Long> mutableLiveData;
                C1046170dDo c1046170dDo2;
                C1043750d9u c1043750d9u;
                C1045350dCU c1045350dCUZk15;
                CmtPageType cmtPageType3;
                int i;
                C1045350dCU c1045350dCUZk16;
                CommentListRecyclerViewModel commentListRecyclerViewModel2;
                AbstractC1045160dCB abstractC1045160dCB;
                CmtModel cmtModel3;
                C1046170dDo c1046170dDo3;
                CmtManagerListResp cmtManagerListResp;
                List<Comment> listLIZ;
                C1045350dCU c1045350dCUZk17;
                CmtModel cmtModel4 = this.LIZ.c;
                if (cmtModel4 != null && (c1045350dCUZk17 = cmtModel4.Zk1()) != null) {
                    c1045350dCUZk17.LIZLLL = Boolean.FALSE;
                }
                if (obj instanceof InterfaceC1045700dD3) {
                    InterfaceC1045700dD3 interfaceC1045700dD3 = (InterfaceC1045700dD3) obj;
                    if (interfaceC1045700dD3.getStatusCode() == 0) {
                        CmtModel cmtModel5 = this.LIZ.c;
                        List<Comment> listGz = null;
                        boolean z2 = true;
                        if (cmtModel5 != null && (c1045350dCUZk15 = cmtModel5.Zk1()) != null) {
                            CmtManagerFetchDataHelper cmtManagerFetchDataHelper = this.LIZ;
                            c1045350dCUZk15.LIZIZ = Long.valueOf(interfaceC1045700dD3.getCursor());
                            c1045350dCUZk15.LIZJ = Boolean.valueOf(interfaceC1045700dD3.isHasMore());
                            cmtManagerFetchDataHelper.getClass();
                            List<Comment> items2 = interfaceC1045700dD3.getItems();
                            if (items2 == null) {
                                items2 = CollectionsKt__CollectionsKt.emptyList();
                            }
                            CommentChangeEvent.DataFetchType dataFetchType = CommentChangeEvent.DataFetchType.LOAD_MORE;
                            CmtModel cmtModel6 = cmtManagerFetchDataHelper.c;
                            if (cmtModel6 != null) {
                                cmtPageType3 = cmtModel6.i;
                            } else {
                                cmtPageType3 = null;
                            }
                            if (cmtPageType3 == CmtPageType.ManagerMain) {
                                i = 224;
                            } else {
                                i = 229;
                            }
                            C1045210dCG c1045210dCG = new C1045210dCG(items2, dataFetchType, i, null, interfaceC1045700dD3, 56);
                            List<Comment> items3 = interfaceC1045700dD3.getItems();
                            if (items3 != null && (!items3.isEmpty()) && (cmtModel3 = cmtManagerFetchDataHelper.c) != null && (c1046170dDo3 = cmtModel3.a) != null && (cmtManagerListResp = c1046170dDo3.LJIIL) != null && (listLIZ = cmtManagerListResp.LIZ()) != null) {
                                listLIZ.addAll(items3);
                            }
                            CmtModel cmtModel7 = cmtManagerFetchDataHelper.c;
                            if (cmtModel7 != null && (c1045350dCUZk16 = cmtModel7.Zk1()) != null && (commentListRecyclerViewModel2 = c1045350dCUZk16.LIZ) != null && (abstractC1045160dCB = commentListRecyclerViewModel2.h) != null) {
                                abstractC1045160dCB.LIZJ(c1045210dCG);
                            }
                        }
                        CmtModel cmtModel8 = this.LIZ.c;
                        if (cmtModel8 != null && (c1046170dDo2 = cmtModel8.a) != null && (c1043750d9u = c1046170dDo2.LIZ) != null) {
                            c1043750d9u.N = Long.valueOf(interfaceC1045700dD3.getTotal());
                        }
                        CmtModel cmtModel9 = this.LIZ.c;
                        if (cmtModel9 != null && (c1046170dDo = cmtModel9.a) != null && (mutableLiveData = c1046170dDo.LJIIJ) != null) {
                            mutableLiveData.setValue(0L);
                        }
                        boolean z3 = C1044770dBY.LIZ;
                        InterfaceC1044810dBc interfaceC1044810dBcLIZLLL2 = this.LIZ.LIZLLL();
                        CmtManagerFetchDataHelper cmtManagerFetchDataHelper2 = this.LIZ;
                        CommentViewDelegate commentViewDelegate2 = cmtManagerFetchDataHelper2.d.F;
                        CmtModel cmtModel10 = cmtManagerFetchDataHelper2.c;
                        if (cmtModel10 != null && (c1045350dCUZk14 = cmtModel10.Zk1()) != null && (commentListRecyclerViewModel = c1045350dCUZk14.LIZ) != null) {
                            listGz = commentListRecyclerViewModel.Gz();
                        }
                        CmtModel cmtModel11 = this.LIZ.c;
                        if (cmtModel11 == null || (c1045350dCUZk13 = cmtModel11.Zk1()) == null || !Intrinsics.areEqual(c1045350dCUZk13.LIZJ, Boolean.TRUE) || (items = interfaceC1045700dD3.getItems()) == null || !(!items.isEmpty())) {
                            z2 = false;
                        }
                        if (C1044770dBY.LIZ) {
                            if (interfaceC1044810dBcLIZLLL2 != null) {
                                interfaceC1044810dBcLIZLLL2.onLoadMoreResult(listGz, z2);
                                return;
                            }
                            return;
                        } else {
                            if (commentViewDelegate2 == null) {
                                return;
                            }
                            commentViewDelegate2.onLoadMoreResult(listGz, z2);
                            return;
                        }
                    }
                }
                onFail(new Exception());
            }
        };
        CmtModel cmtModel3 = this.c;
        String commentToken = null;
        if (cmtModel3 != null) {
            cmtPageType = cmtModel3.i;
        } else {
            cmtPageType = null;
        }
        long jLongValue = 0;
        if (cmtPageType == CmtPageType.ManagerMain) {
            String str2 = cmtModel3.f;
            if (str2 == null) {
                str2 = "";
            }
            Long l = cmtModel3.Zk1().LIZIZ;
            if (l != null) {
                jLongValue = l.longValue();
            }
            String strLIZIZ = LIZIZ();
            CmtModel cmtModel4 = this.c;
            String str3 = cmtModel4.f8937m;
            if (str3 == null) {
                str3 = "";
            }
            Integer num = cmtModel4.l;
            if (num != null) {
                iIntValue = num.intValue();
            }
            VideoCommentPageParam videoCommentPageParamLIZJ = LIZJ();
            if (videoCommentPageParamLIZJ != null) {
                eventType = videoCommentPageParamLIZJ.getEventType();
            } else {
                eventType = null;
            }
            int iLIZ = C16EP.LIZ(eventType);
            CmtModel cmtModel5 = this.c;
            if (cmtModel5 != null) {
                commentToken = cmtModel5.r;
            }
            C1046590dEU.LIZ(str2, jLongValue, strLIZIZ, str3, iIntValue, iLIZ, commentToken, interfaceC1046060dDd);
            return;
        }
        if (cmtModel3 != null) {
            cmtPageType2 = cmtModel3.i;
        } else {
            cmtPageType2 = null;
        }
        if (cmtPageType2 != CmtPageType.ManagerReply) {
            return;
        }
        Comment comment = cmtModel3.e;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        Aweme aweme = this.c.c;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        CmtModel cmtModel6 = this.c;
        String str4 = cmtModel6.g;
        Long l2 = cmtModel6.Zk1().LIZIZ;
        if (l2 != null) {
            jLongValue = l2.longValue();
        }
        CmtModel cmtModel7 = this.c;
        Aweme aweme2 = cmtModel7.c;
        if (aweme2 != null) {
            str = aweme2.authenticationToken;
        } else {
            str = null;
        }
        Comment comment2 = cmtModel7.e;
        if (comment2 != null) {
            commentToken = comment2.getCommentToken();
        }
        C1046590dEU.LIZIZ(cid, aid, str4, jLongValue, str, commentToken, C1045810dDE.LIZ(this.c.c), interfaceC1046060dDd);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0dBK] */
    public CmtManagerFetchDataHelper(FragmentActivity activity, Fragment fragment, CmtModel cmtModel) {
        C1043750d9u c1043750d9uLIZIZ;
        CommentViewDelegate commentViewDelegate;
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = fragment;
        this.c = cmtModel;
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.d = c1043750d9uLIZIZ;
        activity = fragment != 0 ? fragment : activity;
        this.g = activity;
        this.h = true;
        this.i = new InterfaceC1044680dBP() { // from class: X.0dBK
            @Override // X.InterfaceC1044680dBP
            public final void LIZ(String str2, List<ICommentItem> list, boolean z) {
                String strLJI;
                Comment commentLJFF;
                boolean z2;
                String groupId;
                InterfaceC1051350dMA commentTrackNode;
                String enterFrom;
                boolean z3 = C1044770dBY.LIZ;
                CmtManagerFetchDataHelper cmtManagerFetchDataHelper = this.LIZ;
                cmtManagerFetchDataHelper.getClass();
                C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
                LifecycleOwner lifecycleOwner = cmtManagerFetchDataHelper.b;
                if (lifecycleOwner == null) {
                    lifecycleOwner = cmtManagerFetchDataHelper.a;
                }
                c1043210d92.getClass();
                CommentReplyButtonStruct commentReplyButtonStructLJII = C1044770dBY.LJII(C1043210d92.LIZ(lifecycleOwner), this.LIZ.d.F, str2, list);
                String str3 = "";
                if (commentReplyButtonStructLJII == null) {
                    strLJI = "";
                } else {
                    strLJI = commentReplyButtonStructLJII.LJI();
                }
                if (commentReplyButtonStructLJII != null) {
                    commentLJFF = commentReplyButtonStructLJII.LJFF();
                } else {
                    commentLJFF = null;
                }
                CommentLabel commentLabelLIZ = C1037100czB.LIZ(commentLJFF);
                if (commentLabelLIZ != null && commentLabelLIZ.getType() == 21) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!TextUtils.isEmpty(strLJI)) {
                    VideoCommentPageParam videoCommentPageParamLIZJ = this.LIZ.LIZJ();
                    if (videoCommentPageParamLIZJ != null && (enterFrom = videoCommentPageParamLIZJ.getEnterFrom()) != null) {
                        str3 = enterFrom;
                    }
                    VideoCommentPageParam videoCommentPageParamLIZJ2 = this.LIZ.LIZJ();
                    if (videoCommentPageParamLIZJ2 != null) {
                        groupId = videoCommentPageParamLIZJ2.getGroupId();
                    } else {
                        groupId = null;
                    }
                    VideoCommentPageParam videoCommentPageParamLIZJ3 = this.LIZ.LIZJ();
                    if (videoCommentPageParamLIZJ3 != null) {
                        commentTrackNode = videoCommentPageParamLIZJ3.getCommentTrackNode();
                    } else {
                        commentTrackNode = null;
                    }
                    C1062810dee.LJ(str3, groupId, strLJI, z, z2, null, 0, commentTrackNode);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:101:0x01a1  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x00ee  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x0104  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0120  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x0144  */
            /* JADX WARN: Removed duplicated region for block: B:76:0x0148  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x014b  */
            /* JADX WARN: Removed duplicated region for block: B:78:0x014e  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x0151  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x0154  */
            @Override // X.InterfaceC1044680dBP
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(java.lang.String r41, com.ss.android.ugc.aweme.comment.model.Comment r42, java.util.List<com.ss.android.ugc.aweme.comment.api.ICommentItem> r43, boolean r44, java.lang.Integer r45) {
                /*
                    Method dump skipped, instructions count: 421
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1044630dBK.LIZIZ(java.lang.String, com.ss.android.ugc.aweme.comment.model.Comment, java.util.List, boolean, java.lang.Integer):void");
            }
        };
        c1043750d9uLIZIZ.a.observe(activity, new C508300Jpp(new ALambdaS908S0100000_24(this, 122)));
        c1043750d9uLIZIZ.b.observe(activity, new C508300Jpp(new ALambdaS908S0100000_24(this, 123)));
        c1043750d9uLIZIZ.c.observe(activity, new C508300Jpp(new ALambdaS908S0100000_24(this, 124)));
        c1043750d9uLIZIZ.k.observe(activity, new C508300Jpp(new ALambdaS908S0100000_24(this, 125)));
        c1043750d9uLIZIZ.n.observe(activity, new AObjectS162S0100000_24(this, 17));
        if (!C1044770dBY.LIZ && (commentViewDelegate = c1043750d9uLIZIZ.F) != null) {
            if (cmtModel != null) {
                str = cmtModel.f;
            } else {
                str = null;
            }
            commentViewDelegate.e = str;
        }
    }
}
