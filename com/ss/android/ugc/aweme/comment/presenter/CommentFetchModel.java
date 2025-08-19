package com.ss.android.ugc.aweme.comment.presenter;

import X.AbstractC1045160dCB;
import X.AbstractC1046330dE4;
import X.C0IU0;
import X.C1042140d7J;
import X.C1043220d93;
import X.C1043750d9u;
import X.C1045300dCP;
import X.C1045810dDE;
import X.C1046110dDi;
import X.C1046280dDz;
import X.C1046310dE2;
import X.C1046320dE3;
import X.C1046610dEW;
import X.C1047160dFP;
import X.C1048920dIF;
import X.C1049840dJj;
import X.C1052020dNF;
import X.C1052960dOl;
import X.C1053000dOp;
import X.C1053420dPV;
import X.C1059010dYW;
import X.C1059030dYY;
import X.C1064340dh7;
import X.C1294110jfi;
import X.C1570550qra;
import X.C19343610fH;
import X.C471430ITy;
import X.HandlerC1059040dYZ;
import X.InterfaceC1033230csw;
import X.InterfaceC1043310d9C;
import X.InterfaceC410620Fwf;
import X.RunnableC1046350dE6;
import Y.ACallableS411S0100000_24;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import com.ss.android.ugc.aweme.comment.experiment.CommentChunkSecondTimeOutSettings;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentEffectEgg;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.model.CommentReportInfo;
import com.ss.android.ugc.aweme.comment.model.CommentSurprise;
import com.ss.android.ugc.aweme.comment.model.GeneralCommentConfig;
import com.ss.android.ugc.aweme.comment.model.SurveyInfo;
import com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.experiment.CommentFixDuplicateDataSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.log.ReportType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class CommentFetchModel extends AbstractC1046330dE4<Comment, CommentItemList> {
    public Disposable A;
    public String b;
    public String c;
    public String d;
    public int e;
    public InterfaceC1043310d9C f;
    public long g;
    public String h;
    public CommentRoot<?> i;
    public long j;
    public int k;
    public SurveyInfo l;

    /* renamed from: m, reason: collision with root package name */
    public CommentSurprise f9004m;
    public CommentEffectEgg n;
    public CommentReportInfo o;
    public int p;
    public int q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9005t;
    public int u;
    public String v;
    public boolean w;
    public boolean x;
    public InterfaceC1033230csw z;
    public final RunnableC1046350dE6 y = new Runnable() { // from class: X.0dE6
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (C1046360dE7.LIZ()) {
                C1053000dOp.LJI("CommentFetchModel#chunkTimeOutRunnable: chunk time out");
                CommentFetchModel commentFetchModel = this.a;
                commentFetchModel.x = true;
                Message messageObtainMessage = commentFetchModel.mHandler.obtainMessage(2);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                this.a.mHandler.sendMessage(messageObtainMessage);
            }
        }
    };
    public boolean B = true;

    @Override // X.AbstractC1023460cdB
    public final boolean needCheckEmptyForQueryType() {
        if (this.z == null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long LJJ() {
        CommentItemList commentItemList = (CommentItemList) this.mData;
        if (commentItemList != null) {
            return commentItemList.total;
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        CommentItemList commentItemList = (CommentItemList) this.mData;
        if (commentItemList != null) {
            return commentItemList.hasMore;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0dE6] */
    public CommentFetchModel() {
        Keva.getRepo("ab_repo_cold_boot").getBoolean("clear_red_point_cost", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int LJIL() {
        List<? extends Comment> list;
        CommentItemList commentItemList = (CommentItemList) this.mData;
        if (commentItemList != null && (list = commentItemList.items) != null) {
            return list.size();
        }
        return 0;
    }

    @Override // X.C0G80
    public final boolean needInterceptHandleData() {
        if (!this.B) {
            C1064340dh7.LIZIZ.LIZIZ("commentlog_panel_show_list", new C1046610dEW("fetch model isBinding=false", this.b), ReportType.NORMAL);
            return true;
        }
        return super.needInterceptHandleData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public List<Comment> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        CommentItemList commentItemList = (CommentItemList) t2;
        if (commentItemList != null && commentItemList.LJLL() == 2) {
            InterfaceC1043310d9C interfaceC1043310d9C = this.f;
            if (interfaceC1043310d9C == null) {
                return null;
            }
            return interfaceC1043310d9C.Fc0();
        }
        CommentItemList commentItemList2 = (CommentItemList) this.mData;
        if (commentItemList2 == null) {
            return null;
        }
        return commentItemList2.items;
    }

    public final String LJIJJ() {
        String strJoinToString$default;
        List<Comment> items = getItems();
        if (items != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                Comment comment = (Comment) obj;
                Intrinsics.checkNotNullParameter(comment, "<this>");
                if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 0}).contains(Integer.valueOf(comment.getCommentType())) && comment.getCid() != null && !Intrinsics.areEqual(comment.getCid(), "0")) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Comment) it.next()).getCid());
            }
            List listTakeLast = CollectionsKt___CollectionsKt.takeLast(arrayList2, LivePhotoEditExperiments.DEFAULT);
            if (listTakeLast != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listTakeLast, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) != null) {
                return strJoinToString$default;
            }
            return "";
        }
        return "";
    }

    public static long LJIIZILJ(List list) {
        long replyCommentTotal = 0;
        if (list == null) {
            return 0L;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            replyCommentTotal += ((Comment) it.next()).getReplyCommentTotal() + 1;
        }
        return replyCommentTotal;
    }

    public final void LJJI(Exception exc) {
        Message messageObtainMessage = this.mHandler.obtainMessage(3);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.obj = exc;
        this.mHandler.sendMessage(messageObtainMessage);
    }

    @Override // X.C0G80
    public boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2 && (params[1] instanceof C1046280dDz)) {
            return true;
        }
        return false;
    }

    public static void LJJIJIIJIL(long j) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status_code", 1);
            jSONObject.put("duration", System.currentTimeMillis() - j);
            ApmAgent.monitorEvent("comment_list_monitor", jSONObject, null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.pre.com84", "hfetfai", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC1023460cdB
    public void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.l = null;
        this.f9004m = null;
        this.n = null;
        this.h = null;
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.param.api.CommentFetchApiParam");
        C1046280dDz c1046280dDz = (C1046280dDz) obj;
        if (!TextUtils.isEmpty(c1046280dDz.LIZJ)) {
            c1046280dDz.LJII = null;
            c1046280dDz.LJIIIIZZ = null;
            c1046280dDz.LJIIIZ = null;
        }
        c1046280dDz.LJFF = 0;
        c1046280dDz.LJI = 0;
        int i = c1046280dDz.LJIIZILJ;
        C1064340dh7.LIZIZ.LIZIZ("commentlog_panel_show_list", new C1046610dEW("CommentFetchModel refresh list ", C1052020dNF.LJ(c1046280dDz.LIZ, c1046280dDz.LIZIZ)), ReportType.NORMAL);
        boolean z = c1046280dDz.LJIJI;
        this.r = z;
        if (z) {
            this.q++;
        }
        LJIILL(c1046280dDz, 0L, i);
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message msg) {
        AbstractC1045160dCB abstractC1045160dCBTc1;
        CommentListVMData commentListVMDataFx;
        C1043750d9u c1043750d9u;
        MutableLiveData<Boolean> mutableLiveData;
        AbstractC1045160dCB abstractC1045160dCBTc12;
        InterfaceC1043310d9C interfaceC1043310d9C;
        AbstractC1045160dCB abstractC1045160dCBTc13;
        Intrinsics.checkNotNullParameter(msg, "msg");
        resetLoadingStatus(msg);
        Object obj = msg.obj;
        if (obj instanceof Exception) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
            final Exception exc = (Exception) obj;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
            int i = this.mListQueryType;
            if (i != 1) {
                if (i == 4 && (interfaceC1043310d9C = this.f) != null && (abstractC1045160dCBTc13 = interfaceC1043310d9C.Tc1()) != null) {
                    abstractC1045160dCBTc13.LIZJ(new CommentChangeEvent(exc) { // from class: X.0ITx
                        public final Exception LIZIZ;

                        public final int hashCode() {
                            return Objects.hash(this.LIZIZ);
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("CommentChangeEvent$LoadMoreCommentsFailed:%s", this.LIZIZ);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(null);
                            Intrinsics.checkNotNullParameter(exc, "e");
                            this.LIZIZ = exc;
                        }

                        public final boolean equals(Object obj2) {
                            if (this == obj2) {
                                return true;
                            }
                            if (!(obj2 instanceof C471420ITx)) {
                                return false;
                            }
                            return CheckNpe.checkEqual(new Object[]{((C471420ITx) obj2).LIZIZ}, new Object[]{this.LIZIZ});
                        }
                    });
                }
            } else {
                InterfaceC1043310d9C interfaceC1043310d9C2 = this.f;
                if (interfaceC1043310d9C2 != null && (abstractC1045160dCBTc12 = interfaceC1043310d9C2.Tc1()) != null) {
                    abstractC1045160dCBTc12.LIZJ(new C471430ITy(this instanceof C1046110dDi, exc));
                }
            }
            List<InterfaceC410620Fwf> list = this.mNotifyListeners;
            if (list != null) {
                Iterator<InterfaceC410620Fwf> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onFailed(exc);
                }
                return;
            }
            return;
        }
        if (!needInterceptHandleData()) {
            int i2 = msg.what;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        QmiHandler.removeCallbacks2(this.mHandler, this.y);
                        InterfaceC1043310d9C interfaceC1043310d9C3 = this.f;
                        if (interfaceC1043310d9C3 != null && (commentListVMDataFx = interfaceC1043310d9C3.Fx()) != null && (c1043750d9u = commentListVMDataFx.LJIILL) != null && (mutableLiveData = c1043750d9u.f) != null) {
                            mutableLiveData.setValue(Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C1053000dOp.LJI("CommentFetchModel#handleMsg: MSG_CHUNK_UPDATE");
                Object obj2 = msg.obj;
                if (!(obj2 instanceof Map) || obj2 == null) {
                    return;
                }
                QmiHandler.removeCallbacks2(this.mHandler, this.y);
                InterfaceC1043310d9C interfaceC1043310d9C4 = this.f;
                if (interfaceC1043310d9C4 == null || (abstractC1045160dCBTc1 = interfaceC1043310d9C4.Tc1()) == null) {
                    return;
                }
                abstractC1045160dCBTc1.LIZJ(new C0IU0((Map) obj2));
                return;
            }
            Object obj3 = msg.obj;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.model.CommentItemList");
            handleData((CommentItemList) obj3);
            List<InterfaceC410620Fwf> list2 = this.mNotifyListeners;
            if (list2 == null) {
                return;
            }
            Iterator<InterfaceC410620Fwf> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().onSuccess();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // X.AbstractC1023460cdB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void loadMoreList(java.lang.Object... r7) {
        /*
            r6 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = 1
            r3 = r7[r0]
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.param.api.CommentFetchApiParam"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            X.0dDz r3 = (X.C1046280dDz) r3
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r1 = r3.LIZ
            java.lang.String r0 = r3.LIZIZ
            java.lang.String r5 = X.C1052020dNF.LJ(r1, r0)
            T r2 = r6.mData
            com.ss.android.ugc.aweme.comment.model.CommentItemList r2 = (com.ss.android.ugc.aweme.comment.model.CommentItemList) r2
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto La5
            int r0 = r2.LJLILLLLZI()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L2a:
            r3.LJFF = r0
            T r0 = r6.mData
            com.ss.android.ugc.aweme.comment.model.CommentItemList r0 = (com.ss.android.ugc.aweme.comment.model.CommentItemList) r0
            if (r0 == 0) goto L3a
            int r0 = r0.LJLJJI()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L3a:
            r3.LJI = r1
            X.0dh2 r4 = X.C1064340dh7.LIZIZ
            X.0dEW r2 = new X.0dEW
            java.lang.String r0 = "CommentFetchModel loadMore "
            r2.<init>(r0, r5)
            com.ss.android.ugc.aweme.log.ReportType r1 = com.ss.android.ugc.aweme.log.ReportType.NORMAL
            java.lang.String r0 = "commentlog_panel_show_list"
            r4.LIZIZ(r0, r2, r1)
            boolean r0 = r3.LJIJI
            r6.r = r0
            if (r0 != 0) goto L9e
            int r0 = r6.p
            int r0 = r0 + 1
            r6.p = r0
        L58:
            X.0csw r0 = r6.z
            if (r0 == 0) goto L73
            T r0 = r6.mData
            com.ss.android.ugc.aweme.comment.model.CommentItemList r0 = (com.ss.android.ugc.aweme.comment.model.CommentItemList) r0
            if (r0 == 0) goto L8c
            long r1 = r0.cursor
        L64:
            java.lang.Integer r0 = r3.LJIILLIIL
            if (r0 == 0) goto L70
            int r0 = r0.intValue()
        L6c:
            r6.LJIILL(r3, r1, r0)
            return
        L70:
            r0 = 20
            goto L6c
        L73:
            X.0d9C r0 = r6.f
            if (r0 == 0) goto L8f
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData r0 = r0.Fx()
            if (r0 == 0) goto L8f
            X.0d9u r0 = r0.LJIILL
            if (r0 == 0) goto L8f
            java.lang.Integer r0 = r0.Z
            if (r0 == 0) goto L8f
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L8f
        L8c:
            r1 = 0
            goto L64
        L8f:
            boolean r0 = r6.isDataEmpty()
            if (r0 != 0) goto L8c
            T r0 = r6.mData
            com.ss.android.ugc.aweme.comment.model.CommentItemList r0 = (com.ss.android.ugc.aweme.comment.model.CommentItemList) r0
            if (r0 == 0) goto L8c
            long r1 = r0.cursor
            goto L64
        L9e:
            int r0 = r6.q
            int r0 = r0 + 1
            r6.q = r0
            goto L58
        La5:
            r0 = r1
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel.loadMoreList(java.lang.Object[]):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIIJJI(com.ss.android.ugc.aweme.comment.model.CommentItemList r12) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel.LJIIJJI(com.ss.android.ugc.aweme.comment.model.CommentItemList):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJJIIJ, reason: merged with bridge method [inline-methods] */
    public void handleData(CommentItemList data) {
        int size;
        AbstractC1045160dCB abstractC1045160dCBS50;
        AbstractC1045160dCB abstractC1045160dCBS502;
        List<Comment> listLJIIIIZZ;
        Integer numLJJZZIII;
        AbstractC1045160dCB abstractC1045160dCBS503;
        CommentListVMData commentListVMDataFx;
        AbstractC1045160dCB abstractC1045160dCBTc1;
        Integer num;
        boolean z;
        CommentListVMData commentListVMDataFx2;
        C1043750d9u c1043750d9u;
        Intrinsics.checkNotNullParameter(data, "data");
        CommentRoot<?> commentRoot = this.i;
        int size2 = 0;
        if (commentRoot != null && !C1042140d7J.LIZ(commentRoot)) {
            return;
        }
        LJJIJL(data);
        int i = this.mListQueryType;
        List<Comment> listLJIIIIZZ2 = null;
        if (i != 1) {
            if (i == 4) {
                List<? extends Comment> list = data.items;
                if (list != null && !list.isEmpty()) {
                    LJIIJJI(data);
                    CommentItemList commentItemList = (CommentItemList) this.mData;
                    if (commentItemList != null) {
                        commentItemList.total = data.total;
                        commentItemList.cursor = data.cursor;
                    }
                    List<Integer> list2 = C1043220d93.LIZ;
                    InterfaceC1043310d9C interfaceC1043310d9C = this.f;
                    if (interfaceC1043310d9C != null && (commentListVMDataFx2 = interfaceC1043310d9C.Fx()) != null && (c1043750d9u = commentListVMDataFx2.LJIILL) != null) {
                        num = c1043750d9u.Z;
                    } else {
                        num = null;
                    }
                    if (CollectionsKt___CollectionsKt.contains(C1043220d93.LIZ, num)) {
                        CommentItemList commentItemList2 = (CommentItemList) this.mData;
                        if (commentItemList2 != null) {
                            commentItemList2.hasMore = data.hasMore;
                        }
                    } else {
                        CommentItemList commentItemList3 = (CommentItemList) this.mData;
                        if (commentItemList3 != null) {
                            if (data.hasMore && commentItemList3.hasMore) {
                                z = true;
                            } else {
                                z = false;
                            }
                            commentItemList3.hasMore = z;
                        }
                    }
                    CommentItemList commentItemList4 = (CommentItemList) this.mData;
                    if (commentItemList4 != null) {
                        commentItemList4.LLI(data.LJLZ());
                    }
                } else {
                    if (this.mData != 0) {
                        C1064340dh7.LIZIZ.LIZIZ("commentlog_panel_show_list", new C1046610dEW("CommentFetchModel new data is empty ", this.b), ReportType.NORMAL);
                        CommentItemList commentItemList5 = (CommentItemList) this.mData;
                        if (commentItemList5 != null) {
                            commentItemList5.hasMore = false;
                        }
                    }
                    InterfaceC1043310d9C interfaceC1043310d9C2 = this.f;
                    if (interfaceC1043310d9C2 != null && (abstractC1045160dCBTc1 = interfaceC1043310d9C2.Tc1()) != null) {
                        abstractC1045160dCBTc1.LIZJ(new C1045300dCP(data, null));
                    }
                }
            }
        } else {
            LJIIJJI(data);
        }
        Boolean boolLJLJJLL = data.LJLJJLL();
        if (boolLJLJJLL != null) {
            boolean zBooleanValue = boolLJLJJLL.booleanValue();
            if (!this.r) {
                this.f9005t = zBooleanValue;
                InterfaceC1043310d9C interfaceC1043310d9C3 = this.f;
                if (interfaceC1043310d9C3 != null && (commentListVMDataFx = interfaceC1043310d9C3.Fx()) != null) {
                    commentListVMDataFx.LIZLLL = zBooleanValue;
                }
            }
        }
        if (this.f9005t) {
            this.s = false;
            if (this.mListQueryType == 4 && this.p == 1 && !data.hasMore && !this.r && ((numLJJZZIII = data.LJJZZIII()) == null || numLJJZZIII.intValue() <= 0)) {
                InterfaceC1043310d9C interfaceC1043310d9C4 = this.f;
                if (interfaceC1043310d9C4 != null && (abstractC1045160dCBS503 = interfaceC1043310d9C4.s50()) != null) {
                    listLJIIIIZZ2 = abstractC1045160dCBS503.LJIIIIZZ();
                }
                long jLJIIZILJ = LJIIZILJ(listLJIIIIZZ2);
                data.total = jLJIIZILJ;
                CommentItemList commentItemList6 = (CommentItemList) this.mData;
                if (commentItemList6 != null) {
                    commentItemList6.total = jLJIIZILJ;
                }
            } else if (this.q == 1 && !data.hasMore && this.r) {
                InterfaceC1043310d9C interfaceC1043310d9C5 = this.f;
                if (interfaceC1043310d9C5 != null && (abstractC1045160dCBS502 = interfaceC1043310d9C5.s50()) != null && (listLJIIIIZZ = abstractC1045160dCBS502.LJIIIIZZ()) != null) {
                    size = listLJIIIIZZ.size();
                } else {
                    size = 0;
                }
                List<? extends Comment> list3 = data.items;
                if (list3 != null) {
                    size2 = list3.size();
                }
                if (size + size2 <= 40) {
                    InterfaceC1043310d9C interfaceC1043310d9C6 = this.f;
                    if (interfaceC1043310d9C6 != null && (abstractC1045160dCBS50 = interfaceC1043310d9C6.s50()) != null) {
                        listLJIIIIZZ2 = abstractC1045160dCBS50.LJIIIIZZ();
                    }
                    long jLJIIZILJ2 = LJIIZILJ(listLJIIIIZZ2);
                    data.total = jLJIIZILJ2;
                    CommentItemList commentItemList7 = (CommentItemList) this.mData;
                    if (commentItemList7 != null) {
                        commentItemList7.total = jLJIIZILJ2;
                    }
                    this.s = true;
                }
            }
        }
        Task.callInBackground(new ACallableS411S0100000_24(this, 5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIJL(CommentItemList data) {
        int size;
        long size2;
        Integer numValueOf;
        Integer numValueOf2;
        Long lValueOf;
        SurveyInfo surveyInfo;
        Integer numValueOf3;
        int size3;
        List<? extends Comment> listSubList;
        Intrinsics.checkNotNullParameter(data, "data");
        C1046320dE3 c1046320dE3 = this.a;
        c1046320dE3.LIZ.put("Duration", String.valueOf(System.currentTimeMillis() - c1046320dE3.LIZIZ));
        HandlerC1059040dYZ handlerC1059040dYZ = C1059010dYW.LIZ;
        boolean z = this.w;
        boolean z2 = false;
        C1059030dYY c1059030dYYLJ = C1059010dYW.LJ(false);
        if (c1059030dYYLJ != null) {
            c1059030dYYLJ.LJIJJLI = z;
        }
        Integer retryTime = null;
        if (this.mListQueryType == 1 && this.k > 0) {
            List<? extends Comment> list = data.items;
            if (list != null) {
                numValueOf3 = Integer.valueOf(list.size());
            } else {
                numValueOf3 = null;
            }
            int i = this.k;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleData: dataSize ");
            sb.append(numValueOf3);
            sb.append(" limitCount ");
            sb.append(i);
            C1052960dOl.LJI(StringBuilderCache.release(sb));
            if (numValueOf3 != null) {
                numValueOf3.intValue();
                if (numValueOf3.intValue() < i) {
                    C1048920dIF.LJFF(null, "need_more_comment", i - numValueOf3.intValue());
                }
            }
            List<? extends Comment> list2 = data.items;
            if (list2 != null) {
                size3 = list2.size();
            } else {
                size3 = 0;
            }
            int i2 = this.k;
            if (size3 > i2) {
                List<? extends Comment> list3 = data.items;
                if (list3 != null) {
                    listSubList = list3.subList(0, i2);
                } else {
                    listSubList = null;
                }
                data.items = listSubList;
                data.hasMore = true;
                data.cursor = this.k;
            }
        }
        C1046610dEW c1046610dEW = new C1046610dEW("CommentFetchModel CommentItemList response in handle data", this.b);
        String str = this.c;
        if (str != null) {
            c1046610dEW.LIZ.put("method", str);
        }
        c1046610dEW.LIZ.put("expectCount", String.valueOf(this.g));
        c1046610dEW.LIZ.put("listQueryType", String.valueOf(this.mListQueryType));
        if (!TextUtils.isEmpty(data.LJLLLL())) {
            this.h = data.LJLLLL();
        }
        if (this.mListQueryType == 1) {
            List<? extends Comment> list4 = data.items;
            if (list4 != null && !list4.isEmpty()) {
                GeneralCommentConfig generalCommentConfigLJLIIL = data.LJLIIL();
                if (generalCommentConfigLJLIIL != null) {
                    surveyInfo = generalCommentConfigLJLIIL.getSurveyInfo();
                } else {
                    surveyInfo = null;
                }
                this.l = surveyInfo;
            }
            this.f9004m = data.LJJLL();
            this.n = data.LJJLJ();
            List<? extends Comment> list5 = data.items;
            if (list5 != null && !list5.isEmpty()) {
                this.o = data.LJLLI();
            }
            if (((Boolean) CommentFixDuplicateDataSettings.LIZ.getValue()).booleanValue() && !data.hasMore) {
                List<? extends Comment> list6 = data.items;
                if (list6 != null && !list6.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list6) {
                        if (!arrayList.contains(obj)) {
                            arrayList.add(obj);
                        }
                    }
                    list6 = arrayList;
                }
                List<? extends Comment> list7 = data.items;
                if (list7 != null) {
                    numValueOf = Integer.valueOf(list7.size());
                } else {
                    numValueOf = null;
                }
                int iAtLeastZeroInt = NullableExtensionsKt.atLeastZeroInt(numValueOf);
                if (list6 != null) {
                    numValueOf2 = Integer.valueOf(list6.size());
                } else {
                    numValueOf2 = null;
                }
                if (NullableExtensionsKt.atLeastZeroInt(numValueOf2) != iAtLeastZeroInt) {
                    data.items = list6;
                    long j = data.total - iAtLeastZeroInt;
                    if (list6 != null) {
                        lValueOf = Long.valueOf(list6.size());
                    } else {
                        lValueOf = null;
                    }
                    data.total = j + NullableExtensionsKt.LIZIZ(lValueOf);
                }
            }
        }
        this.u = data.LJLLJ();
        this.v = data.sessionId;
        GeneralCommentConfig generalCommentConfigLJLIIL2 = data.LJLIIL();
        if (generalCommentConfigLJLIIL2 != null) {
            retryTime = generalCommentConfigLJLIIL2.getRetryTime();
        }
        C1047160dFP.LIZIZ = retryTime;
        if (data.LJLJL() != null) {
            this.d = data.LJLJL();
        }
        this.a.LIZ(data);
        List<? extends Comment> list8 = data.items;
        if (list8 != null) {
            c1046610dEW.LIZ.put("newRespataSize", String.valueOf(Integer.valueOf(list8.size())));
            c1046610dEW.LIZ.put("realCount", String.valueOf(data.total));
            List<? extends Comment> list9 = data.items;
            if (list9 != null) {
                size2 = list9.size();
            } else {
                size2 = 0;
            }
            this.j = size2;
        }
        String str2 = this.b;
        if (str2 != null) {
            C1046320dE3 c1046320dE32 = this.a;
            c1046320dE32.getClass();
            c1046320dE32.LIZ.put("GroupId", str2);
        }
        String str3 = this.c;
        if (str3 != null) {
            C1046320dE3 c1046320dE33 = this.a;
            c1046320dE33.getClass();
            c1046320dE33.LIZ.put("MethodName", str3);
        }
        this.a.LIZ.put("TotalCount", String.valueOf(data.total));
        C1046320dE3 c1046320dE34 = this.a;
        List<? extends Comment> list10 = data.items;
        if (list10 != null) {
            size = list10.size();
        } else {
            size = 0;
        }
        c1046320dE34.LIZ.put("ActualReturnCount", String.valueOf(size));
        this.a.LIZ.put("Offset", String.valueOf(data.cursor));
        C1046320dE3 c1046320dE35 = this.a;
        if (!c1046320dE35.LIZ.containsKey("UserId") && AccountProxyService.userService().isLogin()) {
            c1046320dE35.LIZ.put("UserId", AccountProxyService.userService().getCurUserId());
        }
        if (!c1046320dE35.LIZ.containsKey("DeviceId")) {
            c1046320dE35.LIZ.put("DeviceId", DeviceRegisterManager.getDeviceId());
        }
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = c1046320dE35.LIZ;
            Intrinsics.checkNotNull(concurrentHashMap, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            TerminalMonitor.monitorCommonLog("aweme_comment_list_api_monitor_log", new JSONObject(concurrentHashMap));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.sta1.com208", "up", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if ((TextUtils.equals(this.c, "v1") || TextUtils.equals(this.c, "v2")) && this.g != 0 && CollectionUtils.isEmpty(data.items)) {
            C1046310dE2 c1046310dE2 = C1046320dE3.LIZJ;
            String str4 = this.c;
            String str5 = this.b;
            long j2 = this.g;
            c1046310dE2.getClass();
            C1046310dE2.LIZ(101, str4, j2, str5, "", "");
        }
        if (CollectionUtils.isEmpty(data.items) && this.mListQueryType == 4) {
            z2 = true;
        }
        this.mIsNewDataEmpty = z2;
        T t2 = this.mData;
        if (t2 != 0) {
            ((CommentItemList) t2).LL(data.LJLILLLLZI());
            CommentItemList commentItemList = (CommentItemList) this.mData;
            if (commentItemList != null) {
                commentItemList.LLD(data.LJLJJI());
            }
            CommentItemList commentItemList2 = (CommentItemList) this.mData;
            if (commentItemList2 != null) {
                commentItemList2.LLF(data.LJLJJL());
            }
        }
        c1046610dEW.LIZ.put("isNewDataEmpty", String.valueOf(this.mIsNewDataEmpty));
        C1064340dh7.LIZIZ.LIZIZ("commentlog_panel_show_list", c1046610dEW, ReportType.NORMAL);
    }

    public static void LJJIJIL(LogPbBean logPbBean, Comment comment) {
        comment.setTimeFormat(C1042140d7J.LJIILL(comment));
        if (logPbBean != null) {
            comment.setSortLogId(logPbBean.getImprId());
        }
        User user = comment.getUser();
        if (user != null) {
            user.setUserDisplayName(UserNameUtils.LIZIZ(user, ""));
        }
        EmojiViewHelper.LJIIL(null, comment.getText(), null);
    }

    public final void LJJII(Task<ChunkDataStream<CommentItemList>> task, final Long l, final Long l2) {
        ChunkDataStream<CommentItemList> result;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentFetchModel:handleChunkTask: aid = ");
        sb.append(this.b);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        final Ref.IntRef intRef = new Ref.IntRef();
        this.x = false;
        if (task != null && (result = task.getResult()) != null) {
            result.subscribe(new ChunkDataObserver<CommentItemList>() { // from class: X.0dE1
                @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                public final void onComplete() {
                    if (intRef.element == 1 && C1046360dE7.LIZ()) {
                        Message messageObtainMessage = this.mHandler.obtainMessage(2);
                        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                        this.mHandler.sendMessage(messageObtainMessage);
                    }
                    C1046400dEB.LIZIZ = true;
                    HandlerC1059040dYZ handlerC1059040dYZ = C1059010dYW.LIZ;
                    C1059010dYW.LJII("success", null);
                    C1053000dOp.LJI("CommentFetchModel#handleChunkTask: onComplete");
                }

                @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                public final void onFailed(Throwable th) throws JSONException {
                    Long l3 = l2;
                    if (l3 != null) {
                        CommentFetchModel commentFetchModel = this;
                        long jLongValue = l3.longValue();
                        commentFetchModel.getClass();
                        CommentFetchModel.LJJIJIIJIL(jLongValue);
                    }
                    if (th instanceof Exception) {
                        this.LJJI((Exception) th);
                    }
                    HandlerC1059040dYZ handlerC1059040dYZ = C1059010dYW.LIZ;
                    C1059010dYW.LJII("fail", th);
                    C1053000dOp.LJI("CommentFetchModel#handleChunkTask: failed");
                }

                @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                public final void onNext(CommentItemList commentItemList) throws JSONException {
                    List<? extends Comment> list;
                    Comment comment;
                    boolean z;
                    Integer numLJJLIIIJLLLLLLLZ;
                    CommentItemList commentItemList2 = commentItemList;
                    intRef.element++;
                    Integer numLJJLIIIJLLLLLLLZ2 = null;
                    if (commentItemList2 != null) {
                        numLJJLIIIJLLLLLLLZ2 = commentItemList2.LJJLIIIJLLLLLLLZ();
                    }
                    if (numLJJLIIIJLLLLLLLZ2 == null || ((numLJJLIIIJLLLLLLLZ = commentItemList2.LJJLIIIJLLLLLLLZ()) != null && numLJJLIIIJLLLLLLLZ.intValue() == 0)) {
                        this.getClass();
                        if (commentItemList2 != null && (list = commentItemList2.items) != null && (comment = (Comment) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && comment.getUser() == null) {
                            if (commentItemList2 == null) {
                                return;
                            }
                        } else {
                            C1053000dOp.LJI("CommentFetchModel#handleChunkTask: first data");
                            Long l3 = l;
                            if (l3 != null && l2 != null) {
                                this.LJJIIZI(commentItemList2, l3.longValue(), l2.longValue());
                            } else {
                                CommentFetchModel.LJJIIZ(this, commentItemList2, 0, false, 6);
                            }
                            Message messageObtainMessage = this.mHandler.obtainMessage(0);
                            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                            messageObtainMessage.obj = commentItemList2;
                            this.mHandler.sendMessage(messageObtainMessage);
                            CommentFetchModel commentFetchModel = this;
                            commentFetchModel.mHandler.postDelayed(commentFetchModel.y, ((Number) CommentChunkSecondTimeOutSettings.LIZ.getValue()).intValue());
                            return;
                        }
                    }
                    Integer numLJJLIIIJLLLLLLLZ3 = commentItemList2.LJJLIIIJLLLLLLLZ();
                    if (numLJJLIIIJLLLLLLLZ3 != null && numLJJLIIIJLLLLLLLZ3.intValue() == 1) {
                        C1046400dEB.LIZ = true;
                        HandlerC1059040dYZ handlerC1059040dYZ = C1059010dYW.LIZ;
                        if (commentItemList2.items != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C1059030dYY c1059030dYYLJ = C1059010dYW.LJ(false);
                        if (c1059030dYYLJ != null) {
                            c1059030dYYLJ.LJJ = false;
                        }
                        C1059030dYY c1059030dYYLJ2 = C1059010dYW.LJ(false);
                        if (c1059030dYYLJ2 != null) {
                            c1059030dYYLJ2.LJIL = z;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        List<? extends Comment> list2 = commentItemList2.items;
                        if (list2 != null) {
                            for (Comment comment2 : list2) {
                                C1046480dEJ.LIZ(comment2, linkedHashMap);
                                List<Comment> replyComments = comment2.getReplyComments();
                                if (replyComments != null) {
                                    Iterator<T> it = replyComments.iterator();
                                    while (it.hasNext()) {
                                        C1046480dEJ.LIZ((Comment) it.next(), linkedHashMap);
                                    }
                                }
                            }
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("CommentFetchModel#handleChunkTask: second data ");
                        sb2.append(Integer.valueOf(linkedHashMap.size()));
                        C1053000dOp.LJI(StringBuilderCache.release(sb2));
                        if (linkedHashMap.size() == 0) {
                            if (C1046360dE7.LIZ()) {
                                CommentFetchModel commentFetchModel2 = this;
                                if (!commentFetchModel2.x) {
                                    Message messageObtainMessage2 = commentFetchModel2.mHandler.obtainMessage(2);
                                    Intrinsics.checkNotNullExpressionValue(messageObtainMessage2, "obtainMessage(...)");
                                    this.mHandler.sendMessage(messageObtainMessage2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        C1046400dEB.LIZJ = true;
                        Message messageObtainMessage3 = this.mHandler.obtainMessage(1);
                        Intrinsics.checkNotNullExpressionValue(messageObtainMessage3, "obtainMessage(...)");
                        messageObtainMessage3.obj = linkedHashMap;
                        this.mHandler.sendMessage(messageObtainMessage3);
                    }
                }
            });
        }
    }

    public final void LJJIIZI(CommentItemList commentItemList, long j, long j2) throws JSONException {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status_code", 0);
            jSONObject.put("duration", System.currentTimeMillis() - j2);
            ApmAgent.monitorEvent("comment_list_monitor", jSONObject, null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.pre.com84", "hdeffetres", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (j == 0) {
            i = 3;
        } else {
            i = 0;
        }
        LJJIIZ(this, commentItemList, i, false, 4);
    }

    public final C1049840dJj LJIILIIL(C1046280dDz c1046280dDz, long j, int i) {
        int iIntValue;
        int iIntValue2;
        String str;
        String str2 = c1046280dDz.LIZJ;
        Integer num = c1046280dDz.LJII;
        Integer num2 = c1046280dDz.LJIIIIZZ;
        String str3 = c1046280dDz.LJIIIZ;
        Integer num3 = c1046280dDz.LJFF;
        if (num3 != null) {
            iIntValue = num3.intValue();
        } else {
            iIntValue = 0;
        }
        Integer num4 = c1046280dDz.LJI;
        if (num4 != null) {
            iIntValue2 = num4.intValue();
        } else {
            iIntValue2 = 0;
        }
        int iLIZIZ = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
        String str4 = this.b;
        int iLIZIZ2 = C1294110jfi.LIZIZ();
        Long l = c1046280dDz.LIZLLL;
        int i2 = c1046280dDz.LJ;
        String str5 = c1046280dDz.LJIILIIL;
        int i3 = c1046280dDz.LJIIJ;
        int i4 = c1046280dDz.LJIIJJI;
        String str6 = c1046280dDz.LJIIL;
        Long l2 = c1046280dDz.LJIJ;
        CommentRoot<?> commentRoot = c1046280dDz.LIZ;
        Integer num5 = c1046280dDz.LJIILL;
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        if (awemeLIZIZ != null) {
            str = awemeLIZIZ.authenticationToken;
        } else {
            str = null;
        }
        return new C1049840dJj(str4, j, i, str2, iLIZIZ, iLIZIZ2, l, i2, str5, iIntValue, iIntValue2, num, num2, str3, i3, i4, str6, false, l2, null, commentRoot, num5, null, str, C1045810dDE.LIZ(C1052020dNF.LIZIZ(c1046280dDz.LIZ)), c1046280dDz.LJIJI, c1046280dDz.LJIJJ, this.v, LJIJJ(), 0, C1570550qra.LIZ(), null, c1046280dDz.LJIL, c1046280dDz.LJJ, null, c1046280dDz.LJJI, null, 0, 1086324736, 105);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x019d  */
    /* JADX WARN: Type inference failed for: r1v4, types: [bolts.Task<com.ss.android.ugc.aweme.comment.model.CommentItemList>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(final X.C1046280dDz r19, final long r20, final int r22) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel.LJIILL(X.0dDz, long, int):void");
    }

    public static void LJJIIZ(CommentFetchModel commentFetchModel, CommentItemList commentItemList, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 3;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        commentFetchModel.getClass();
        if (commentItemList != null) {
            LogPbBean logPbBeanLJJLIIIJLJLI = commentItemList.LJJLIIIJLJLI();
            List<? extends Comment> list = commentItemList.items;
            if (list != null) {
                for (Comment comment : list) {
                    LJJIJIL(logPbBeanLJJLIIIJLJLI, comment);
                    List<Comment> replyComments = comment.getReplyComments();
                    if (replyComments != null) {
                        for (Comment comment2 : replyComments) {
                            comment2.setParentSortTags(comment.getSortTags());
                            comment2.setFirstLevelCommentText(comment.getText());
                            LJJIJIL(logPbBeanLJJLIIIJLJLI, comment2);
                        }
                    }
                }
            }
            C1053420dPV.LIZIZ(i, commentItemList.items, z, commentFetchModel instanceof C1046110dDi);
        }
    }
}
