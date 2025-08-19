package com.bytedance.android.shopping.anchorv3.commentv2.model;

import X.C0DMN;
import X.C0DOI;
import X.C0DS6;
import X.C0DXT;
import X.C15PA;
import X.C15Q7;
import X.C15SF;
import X.C15SI;
import X.C20564015Rz;
import X.C344710DWo;
import X.C359160Dvr;
import X.C492101p6;
import X.InterfaceC20565515So;
import Y.AConsumerS129S0100000_42;
import Y.AObjectS68S0200000_7;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.model.response.CommentSurveyDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv3.comment.PostSource;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentExtras;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.api.SliceCellData;
import com.bytedance.android.shopping.anchorv3.commentv2.api.TabModel;
import com.bytedance.android.shopping.anchorv3.commentv2.api.ToastData;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class CommentViewModelV2 implements InterfaceC20565515So {
    public Function0<Unit> A;
    public boolean B;
    public HashMap<String, Boolean> C;
    public final boolean D;
    public boolean b;
    public boolean d;
    public boolean e;
    public Map<?, ?> f;
    public int h;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7013m;
    public boolean n;
    public Context o;
    public CommentDataManagerNew s;
    public CommentParams u;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(14));
    public final List<Long> c = new ArrayList();
    public long g = 10;
    public StatTagItem i = new StatTagItem(1, -1, "", "全部", -2, true, "", 0);
    public StatTagItem j = new StatTagItem(-1, -1, "", "", -2, true, "", 0);
    public boolean k = C344710DWo.LIZ(0);
    public boolean l = C359160Dvr.LIZ(0);
    public boolean p = true;
    public final Map<String, String> q = new LinkedHashMap();
    public final C15SF r = new C15SF(this);

    /* renamed from: t, reason: collision with root package name */
    public TabModel f7014t = new TabModel();
    public final Lazy v = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(13));
    public final MutableLiveData<C15PA> w = new MutableLiveData<>();
    public final MutableLiveData<ToastData> x = new MutableLiveData<>();
    public final MutableLiveData<C15Q7> y = new MutableLiveData<>();
    public final MutableLiveData<CommentSurveyDTO> z = new MutableLiveData<>();

    @Override // X.InterfaceC20565515So
    public final void LJJIIJ() {
        this.d = true;
    }

    @Override // X.InterfaceC20565515So
    public final void LJJIJLIJ() {
        this.e = true;
    }

    @Override // X.InterfaceC20565515So
    public final void LJJJJI() {
    }

    @Override // X.InterfaceC20565515So
    public final CommentParams LJI() {
        return this.u;
    }

    @Override // X.InterfaceC20565515So
    public final boolean LJII() {
        return this.e;
    }

    @Override // X.InterfaceC20565515So
    public final StatTagItem LJIIIZ() {
        return this.i;
    }

    @Override // X.InterfaceC20565515So
    public final List<Long> LJIIJJI() {
        return this.c;
    }

    @Override // X.InterfaceC20565515So
    public final StatTagItem LJIJ() {
        return this.j;
    }

    @Override // X.InterfaceC20565515So
    public final Map<?, ?> LJJI() {
        return this.f;
    }

    @Override // X.InterfaceC20565515So
    public final boolean LJJII() {
        return this.b;
    }

    @Override // X.InterfaceC20565515So
    public final boolean LJJIJIIJI() {
        return this.d;
    }

    @Override // X.InterfaceC20565515So
    public final boolean LJJIJIL() {
        return this.f7013m;
    }

    @Override // X.InterfaceC20565515So
    public final StatTagItem LJJIL() {
        return this.j;
    }

    @Override // X.InterfaceC20565515So
    public final int LJJIZ() {
        return this.h;
    }

    @Override // X.InterfaceC20565515So
    public final TabModel LJJJ() {
        return this.f7014t;
    }

    @Override // X.InterfaceC20565515So
    public final RecyclerView.RecycledViewPool LJIILIIL() {
        return (RecyclerView.RecycledViewPool) this.a.getValue();
    }

    @Override // X.InterfaceC20565515So
    public final void LJIJJLI() {
        CommentParams commentParams = this.u;
        if (commentParams != null) {
            commentParams.setTopCommentIds(null);
        }
    }

    public final C15Q7 LJIL() {
        return this.y.getValue();
    }

    @Override // X.InterfaceC20565515So
    public final C15PA LJJIII() {
        return this.w.getValue();
    }

    @Override // X.InterfaceC20565515So
    public final List<String> LJJJI() {
        return CollectionsKt___CollectionsKt.toMutableList(((LinkedHashMap) this.q).values());
    }

    @Override // X.InterfaceC20565515So
    public final int getDataType() {
        CommentParams commentParams = this.u;
        if (commentParams != null) {
            return commentParams.getDataType();
        }
        return 0;
    }

    @Override // X.InterfaceC20565515So
    public final String getProductId() {
        CommentParams commentParams = this.u;
        if (commentParams != null) {
            return commentParams.getProductId();
        }
        return null;
    }

    public final String LIZJ() {
        CommentExtras commentExtras;
        String commentMonitorName;
        CommentParams commentParams = this.u;
        if (commentParams == null || (commentExtras = commentParams.getCommentExtras()) == null || (commentMonitorName = commentExtras.getCommentMonitorName()) == null) {
            return "";
        }
        return commentMonitorName;
    }

    @Override // X.InterfaceC20565515So
    public final void LJIJJ() {
        this.k = false;
        CommentParams commentParams = this.u;
        if (commentParams != null && commentParams.enableTagRevision()) {
            CommentDataManagerNew commentDataManagerNew = this.s;
            if (commentDataManagerNew != null) {
                commentDataManagerNew.LIZ(CommentRefreshFrom.REMOVE_NPS);
                return;
            }
            return;
        }
        this.r.LJII(CommentRefreshFrom.REMOVE_NPS);
    }

    @Override // X.InterfaceC20565515So
    public final String LJJJJIZL() {
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(((LinkedHashMap) this.q).values(), "/", null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() == 0) {
            return null;
        }
        return strJoinToString$default;
    }

    @Override // X.InterfaceC20565515So
    public final MutableLiveData getAdapterData() {
        CommentParams commentParams = this.u;
        if (commentParams != null && commentParams.enableTagRevision()) {
            CommentDataManagerNew commentDataManagerNew = this.s;
            if (commentDataManagerNew != null) {
                return commentDataManagerNew.LJIIJJI;
            }
            return null;
        }
        return this.r.LJIIJJI;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    @Override // X.InterfaceC20565515So
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL() {
        /*
            r12 = this;
            com.bytedance.android.shopping.anchorv3.comment.model.CommentParams r0 = r12.u
            r7 = 0
            if (r0 == 0) goto L29
            boolean r1 = r0.enableTagRevision()
            r0 = 1
            if (r1 != r0) goto L29
        Lc:
            r5 = 0
            r4 = 3
            if (r0 == 0) goto L2b
            com.bytedance.android.shopping.anchorv3.commentv2.model.CommentDataManagerNew r6 = r12.s
            if (r6 == 0) goto L28
            com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom r11 = com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom.LOAD_MORE
            com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom.monitorInteractionStart$default(r11, r5, r7, r4, r5)
            com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2 r0 = r6.LIZ
            com.bytedance.android.shopping.anchorv3.commentv2.api.TabModel r0 = r0.f7014t
            long r8 = r0.getId()
            boolean r10 = r0.isStat()
            r6.LIZLLL(r7, r8, r10, r11)
        L28:
            return
        L29:
            r0 = 0
            goto Lc
        L2b:
            X.15SF r3 = r12.r
            com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2 r0 = r3.LIZ
            com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r2 = r0.i
            com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r1 = r0.j
            com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom r0 = com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom.LOAD_MORE
            com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom.monitorInteractionStart$default(r0, r5, r7, r4, r5)
            r3.LJI(r2, r1, r0, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2.LJIILJJIL():void");
    }

    @Override // X.InterfaceC20565515So
    public final void LJIILL() {
        if (this.B) {
            return;
        }
        this.B = true;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECCommentCommentViewModelV2");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("评价列表 上报首帧埋点 ");
        sb.append(System.currentTimeMillis());
        eCLoggerTag.i(StringBuilderCache.release(sb));
        C0DOI.LJFF(LIZJ()).LJII();
    }

    @Override // X.InterfaceC20565515So
    public final boolean LJIIL() {
        CommentParams commentParams = this.u;
        if (commentParams != null && commentParams.enableTagRevision()) {
            if (this.f7013m && this.b && this.n && this.f7014t.getId() == CommentStatIdEnum.PIC_VIDEO.getStatId() && this.f7014t.isStat()) {
                return true;
            }
            return false;
        }
        if (this.f7013m && this.i.getId() == CommentStatIdEnum.PIC_VIDEO.getStatId() && this.b && this.n) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20565515So
    public final boolean LJJIIJZLJL() {
        List<StatTagItem> list;
        SliceCellData sliceCellData;
        String bizData;
        CommentParams commentParams = this.u;
        if (commentParams != null && commentParams.enableTagRevision()) {
            CommentDataManagerNew commentDataManagerNew = this.s;
            if (commentDataManagerNew != null && (sliceCellData = commentDataManagerNew.LIZJ) != null && (bizData = sliceCellData.getBizData()) != null && StringsKt__StringsKt.contains$default((CharSequence) bizData, (CharSequence) "图/视频", false, 2, (Object) null)) {
                return true;
            }
            return false;
        }
        C15Q7 value = this.y.getValue();
        if (value != null && (list = value.LIZLLL) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((StatTagItem) it.next()).getId() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public CommentViewModelV2() {
        C0DMN.LIZ.getClass();
        this.C = C0DMN.LIZ();
        this.D = C0DS6.LIZ();
    }

    @Override // X.InterfaceC20565515So
    public final void LJIILLIIL(int i) {
        this.h = i;
    }

    @Override // X.InterfaceC20565515So
    public final void LJJIJL(Map<?, ?> map) {
        this.f = map;
    }

    public final void LJJJJL(C15Q7 c15q7) {
        this.y.postValue(c15q7);
    }

    @Override // X.InterfaceC20565515So
    public final void LJJIJ(CommentRefreshFrom refreshFrom) {
        Intrinsics.checkNotNullParameter(refreshFrom, "refreshFrom");
        Function0<Unit> function0 = this.A;
        if (function0 != null) {
            function0.invoke();
        }
        CommentParams commentParams = this.u;
        if (commentParams != null && commentParams.enableTagRevision()) {
            CommentDataManagerNew commentDataManagerNew = this.s;
            if (commentDataManagerNew != null) {
                commentDataManagerNew.LIZ(refreshFrom);
                return;
            }
            return;
        }
        this.r.LJII(refreshFrom);
    }

    public final void LJJJJJ(LifecycleOwner owner, Observer<C15Q7> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.y.observe(owner, observer);
    }

    public final void LJJJJJL(LifecycleOwner owner, AObjectS68S0200000_7 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.z.observe(owner, observer);
    }

    @Override // X.InterfaceC20565515So
    public final void LJIJI(boolean z, CommentNodeVO diggedComment) {
        List<CommentNodeVO> list;
        List<CommentNodeVO> list2;
        List<CommentNodeVO> list3;
        List<CommentNodeVO> list4;
        Intrinsics.checkNotNullParameter(diggedComment, "diggedComment");
        CommentParams commentParams = this.u;
        if (commentParams != null && commentParams.enableTagRevision()) {
            CommentDataManagerNew commentDataManagerNew = this.s;
            if (commentDataManagerNew != null) {
                if (z) {
                    C15SI c15si = commentDataManagerNew.LJ;
                    if (c15si != null && (list4 = c15si.LIZ) != null) {
                        for (CommentNodeVO commentNodeVO : list4) {
                            if (commentNodeVO.getId() == diggedComment.getId()) {
                                commentNodeVO.setLiked(diggedComment.getLiked());
                                commentNodeVO.setLikes(diggedComment.getLikes());
                            }
                        }
                        return;
                    }
                    return;
                }
                C15SI c15si2 = commentDataManagerNew.LIZLLL;
                if (c15si2 != null && (list3 = c15si2.LIZ) != null) {
                    for (CommentNodeVO commentNodeVO2 : list3) {
                        if (commentNodeVO2.getId() == diggedComment.getId()) {
                            commentNodeVO2.setLiked(diggedComment.getLiked());
                            commentNodeVO2.setLikes(diggedComment.getLikes());
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        C15SF c15sf = this.r;
        c15sf.getClass();
        if (z) {
            C15SI c15si3 = c15sf.LIZLLL;
            if (c15si3 != null && (list2 = c15si3.LIZ) != null) {
                for (CommentNodeVO commentNodeVO3 : list2) {
                    if (commentNodeVO3.getId() == diggedComment.getId()) {
                        commentNodeVO3.setLiked(diggedComment.getLiked());
                        commentNodeVO3.setLikes(diggedComment.getLikes());
                    }
                }
                return;
            }
            return;
        }
        C15SI c15si4 = c15sf.LIZJ;
        if (c15si4 != null && (list = c15si4.LIZ) != null) {
            for (CommentNodeVO commentNodeVO4 : list) {
                if (commentNodeVO4.getId() == diggedComment.getId()) {
                    commentNodeVO4.setLiked(diggedComment.getLiked());
                    commentNodeVO4.setLikes(diggedComment.getLikes());
                }
            }
        }
    }

    @Override // X.InterfaceC20565515So
    public final void LJJIJIIJIL(long j, long j2, final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((CompositeDisposable) this.v.getValue()).add(C0DXT.LIZJ(j, j2).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS888S0100000_4((Function1) callback, 68), 11), new AConsumerS129S0100000_42((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2$syncCommentAction$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                callback.invoke(Boolean.FALSE);
                return Unit.INSTANCE;
            }
        }, 11)));
    }

    @Override // X.InterfaceC20565515So
    public final void LJIIZILJ(PostSource source, int i, int i2) {
        String userId;
        String userId2;
        Intrinsics.checkNotNullParameter(source, "source");
        String str = "";
        if (source == PostSource.CLICK) {
            CommentParams commentParams = this.u;
            if (commentParams == null || (userId2 = commentParams.getUserId()) == null) {
                userId2 = "";
            }
            String productId = getProductId();
            if (productId != null) {
                str = productId;
            }
            ((CompositeDisposable) this.v.getValue()).add(C0DXT.LIZ(userId2, str, i, C492101p6.LIZJ(this.c), 0).doOnError(new AConsumerS129S0100000_42((Function1) AFLambdaS377S0000000_19.get$arr$(93), 11)).subscribe());
            return;
        }
        if (source != PostSource.NOT_CLICK) {
            return;
        }
        ECBaseHostService eCBaseHostService = ECBaseHostService.INSTANCE;
        int i3 = eCBaseHostService.getIECSPService().getInt("comment_questionnaire_show_counts", 0) + 1;
        if (i3 >= i2) {
            CommentParams commentParams2 = this.u;
            if (commentParams2 == null || (userId = commentParams2.getUserId()) == null) {
                userId = "";
            }
            String productId2 = getProductId();
            if (productId2 != null) {
                str = productId2;
            }
            ((CompositeDisposable) this.v.getValue()).add(C0DXT.LIZ(userId, str, i, C492101p6.LIZJ(this.c), 2).doOnError(new AConsumerS129S0100000_42((Function1) AFLambdaS377S0000000_19.get$arr$(94), 11)).subscribe());
            return;
        }
        eCBaseHostService.getIECSPService().setInt("comment_questionnaire_show_counts", i3);
    }

    @Override // X.InterfaceC20565515So
    public final void LJJ(JSONObject params, PromotionProductCommentSurveyDTO surveyV2, final boolean z, final String successString) {
        String string;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(surveyV2, "surveyV2");
        Intrinsics.checkNotNullParameter(successString, "successString");
        String surveyId = surveyV2.getSurveyId();
        if (surveyId == null) {
            surveyId = "";
        }
        int iOptInt = params.optInt("selectedOption", -1);
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("selectedSubOptions");
        if (jSONArrayOptJSONArray == null || (string = jSONArrayOptJSONArray.toString()) == null) {
            string = "";
        }
        String strOptString = params.optString("contentText", "");
        C344710DWo.LIZIZ(0);
        Intrinsics.checkNotNull(strOptString);
        C0DXT.LIZIZ(surveyId, 0, iOptInt, string, strOptString, C20564015Rz.LIZ("ecom_group_type", this.u), C20564015Rz.LIZ("source_method", this.u), C20564015Rz.LIZ("carrier_source", this.u), C20564015Rz.LIZ("store_type", this.u)).subscribe(new io.reactivex.Observer<Object>() { // from class: X.15QH
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onNext(Object t2) {
                Context context;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (!z && (context = this.o) != null) {
                    ECToast.INSTANCE.showToast(context, successString, null);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ce  */
    @Override // X.InterfaceC20565515So
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZI(com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r26, com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r27, boolean r28, com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom r29, com.bytedance.android.shopping.anchorv3.commentv2.api.TabModel r30) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2.LJJIIZI(com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem, com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem, boolean, com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom, com.bytedance.android.shopping.anchorv3.commentv2.api.TabModel):void");
    }
}
