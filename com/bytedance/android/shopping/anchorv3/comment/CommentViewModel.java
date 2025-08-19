package com.bytedance.android.shopping.anchorv3.comment;

import X.C0DMN;
import X.C0DOI;
import X.C0DS6;
import X.C0DXT;
import X.C15PA;
import X.C15Q7;
import X.C15SE;
import X.C15SI;
import X.C20564015Rz;
import X.C344710DWo;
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
import com.bytedance.android.shopping.anchorv3.comment.model.CommentExtras;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.api.TabModel;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class CommentViewModel implements InterfaceC20565515So {
    public static final /* synthetic */ int C = 0;
    public final Lazy A;
    public final Lazy B;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(7));
    public CommentParams b;
    public HashMap<String, Boolean> c;
    public final boolean d;
    public final MutableLiveData<CommentSurveyDTO> e;
    public final List<Long> f;
    public final MutableLiveData<C15Q7> g;
    public final MutableLiveData<C15PA> h;
    public final Map<String, String> i;
    public boolean j;
    public boolean k;
    public final StatTagItem l;

    /* renamed from: m, reason: collision with root package name */
    public final TabModel f7000m;
    public Map<?, ?> n;
    public Function0<Unit> o;
    public final String p;
    public boolean q;
    public final Set<String> r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public Context f7001t;
    public boolean u;
    public long v;
    public boolean w;
    public boolean x;
    public boolean y;
    public final C15SE z;

    @Override // X.InterfaceC20565515So
    public final C15PA LJJIII() {
        return null;
    }

    @Override // X.InterfaceC20565515So
    public final void LJJIIJ() {
        this.j = true;
    }

    @Override // X.InterfaceC20565515So
    public final void LJJIIZI(StatTagItem statItem, StatTagItem tagItem, boolean z, CommentRefreshFrom refreshFrom, TabModel tabModel) {
        Intrinsics.checkNotNullParameter(statItem, "statItem");
        Intrinsics.checkNotNullParameter(tagItem, "tagItem");
        Intrinsics.checkNotNullParameter(refreshFrom, "refreshFrom");
    }

    @Override // X.InterfaceC20565515So
    public final void LJJIJLIJ() {
        this.k = true;
    }

    @Override // X.InterfaceC20565515So
    public final List<String> LJJJI() {
        return null;
    }

    @Override // X.InterfaceC20565515So
    public final void LJJJJI() {
    }

    @Override // X.InterfaceC20565515So
    public final CommentParams LJI() {
        return this.b;
    }

    @Override // X.InterfaceC20565515So
    public final boolean LJII() {
        return this.k;
    }

    @Override // X.InterfaceC20565515So
    public final List<Long> LJIIJJI() {
        return this.f;
    }

    @Override // X.InterfaceC20565515So
    public final Map<?, ?> LJJI() {
        return this.n;
    }

    @Override // X.InterfaceC20565515So
    public final boolean LJJII() {
        return this.x;
    }

    @Override // X.InterfaceC20565515So
    public final boolean LJJIJIIJI() {
        return this.j;
    }

    @Override // X.InterfaceC20565515So
    public final boolean LJJIJIL() {
        return this.u;
    }

    @Override // X.InterfaceC20565515So
    public final StatTagItem LJJIL() {
        return this.l;
    }

    @Override // X.InterfaceC20565515So
    public final int LJJIZ() {
        return this.s;
    }

    @Override // X.InterfaceC20565515So
    public final TabModel LJJJ() {
        return this.f7000m;
    }

    @Override // X.InterfaceC20565515So
    public final StatTagItem LJIJ() {
        return this.z.LJII;
    }

    @Override // X.InterfaceC20565515So
    public final MutableLiveData getAdapterData() {
        return this.z.LJI;
    }

    public final String LIZJ() {
        CommentParams commentParams = this.b;
        if (commentParams != null) {
            return commentParams.getReferKolId();
        }
        return null;
    }

    @Override // X.InterfaceC20565515So
    public final RecyclerView.RecycledViewPool LJIILIIL() {
        return (RecyclerView.RecycledViewPool) this.A.getValue();
    }

    @Override // X.InterfaceC20565515So
    public final void LJIILJJIL() {
        C15SE c15se = this.z;
        c15se.LJII(c15se.LJII, false);
    }

    @Override // X.InterfaceC20565515So
    public final void LJIJJ() {
        this.y = false;
        this.z.LJIIIIZZ();
    }

    @Override // X.InterfaceC20565515So
    public final void LJIJJLI() {
        CommentParams commentParams = this.b;
        if (commentParams != null) {
            commentParams.setTopCommentIds(null);
        }
    }

    @Override // X.InterfaceC20565515So
    public final int getDataType() {
        CommentParams commentParams = this.b;
        if (commentParams != null) {
            return commentParams.getDataType();
        }
        return 0;
    }

    @Override // X.InterfaceC20565515So
    public final String getProductId() {
        CommentParams commentParams = this.b;
        if (commentParams != null) {
            return commentParams.getProductId();
        }
        return null;
    }

    @Override // X.InterfaceC20565515So
    public final StatTagItem LJIIIZ() {
        return new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L);
    }

    @Override // X.InterfaceC20565515So
    public final String LJJJJIZL() {
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(((LinkedHashMap) this.i).values(), "/", null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() <= 0) {
            return null;
        }
        return strJoinToString$default;
    }

    @Override // X.InterfaceC20565515So
    public final boolean LJIIL() {
        if (this.u && this.z.LJII.isStat() && this.z.LJII.getId() == 2 && this.x && this.w) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20565515So
    public final boolean LJJIIJZLJL() {
        List<StatTagItem> list;
        C15Q7 value = this.g.getValue();
        if (value != null && (list = value.LIZLLL) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((StatTagItem) it.next()).getId() == 2) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC20565515So
    public final void LJIILL() {
        String commentMonitorName;
        CommentExtras commentExtras;
        if (this.q) {
            return;
        }
        this.q = true;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag(this.p);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("评价列表 上报首帧埋点 ");
        sb.append(System.currentTimeMillis());
        eCLoggerTag.i(StringBuilderCache.release(sb));
        CommentParams commentParams = this.b;
        if (commentParams == null || (commentExtras = commentParams.getCommentExtras()) == null || (commentMonitorName = commentExtras.getCommentMonitorName()) == null) {
            commentMonitorName = "";
        }
        C0DOI.LJFF(commentMonitorName).LJII();
    }

    public CommentViewModel() {
        C0DMN.LIZ.getClass();
        this.c = C0DMN.LIZ();
        this.d = C0DS6.LIZ();
        this.e = new MutableLiveData<>();
        this.f = new ArrayList();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new LinkedHashMap();
        this.l = new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L);
        this.f7000m = new TabModel();
        this.p = "ECCommentCommentViewModel";
        this.r = new LinkedHashSet();
        this.v = 10L;
        this.y = C344710DWo.LIZ(0);
        this.z = new C15SE(this);
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(9));
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(8));
    }

    @Override // X.InterfaceC20565515So
    public final void LJIILLIIL(int i) {
        this.s = i;
    }

    @Override // X.InterfaceC20565515So
    public final void LJJIJL(Map<?, ?> map) {
        this.n = map;
    }

    @Override // X.InterfaceC20565515So
    public final void LJJIJ(CommentRefreshFrom refreshFrom) {
        Intrinsics.checkNotNullParameter(refreshFrom, "refreshFrom");
        this.z.LJIIIIZZ();
    }

    public final void LJIL(LifecycleOwner owner, AObjectS68S0200000_7 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.e.observe(owner, observer);
    }

    public static void LJJJJJ(CommentViewModel commentViewModel, StatTagItem curCheckedTagItem) {
        commentViewModel.getClass();
        Intrinsics.checkNotNullParameter(curCheckedTagItem, "curCheckedTagItem");
        C15SE c15se = commentViewModel.z;
        c15se.getClass();
        c15se.LJII(curCheckedTagItem, false);
    }

    @Override // X.InterfaceC20565515So
    public final void LJIJI(boolean z, CommentNodeVO diggedComment) {
        List<CommentNodeVO> list;
        List<CommentNodeVO> list2;
        Intrinsics.checkNotNullParameter(diggedComment, "diggedComment");
        C15SE c15se = this.z;
        c15se.getClass();
        if (z) {
            C15SI c15si = c15se.LIZLLL;
            if (c15si != null && (list2 = c15si.LIZ) != null) {
                for (CommentNodeVO commentNodeVO : list2) {
                    if (commentNodeVO.getId() == diggedComment.getId()) {
                        commentNodeVO.setLiked(diggedComment.getLiked());
                        commentNodeVO.setLikes(diggedComment.getLikes());
                    }
                }
                return;
            }
            return;
        }
        C15SI c15si2 = c15se.LIZJ;
        if (c15si2 != null && (list = c15si2.LIZ) != null) {
            for (CommentNodeVO commentNodeVO2 : list) {
                if (commentNodeVO2.getId() == diggedComment.getId()) {
                    commentNodeVO2.setLiked(diggedComment.getLiked());
                    commentNodeVO2.setLikes(diggedComment.getLikes());
                }
            }
        }
    }

    @Override // X.InterfaceC20565515So
    public final void LJJIJIIJIL(long j, long j2, final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((CompositeDisposable) this.a.getValue()).add(C0DXT.LIZJ(j, j2).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS888S0100000_4((Function1) callback, 66), 8), new AConsumerS129S0100000_42((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.comment.CommentViewModel$syncCommentAction$2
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
        }, 8)));
    }

    @Override // X.InterfaceC20565515So
    public final void LJIIZILJ(PostSource source, int i, int i2) {
        String userId;
        String userId2;
        Intrinsics.checkNotNullParameter(source, "source");
        String str = "";
        if (source == PostSource.CLICK) {
            CommentParams commentParams = this.b;
            if (commentParams == null || (userId2 = commentParams.getUserId()) == null) {
                userId2 = "";
            }
            String productId = getProductId();
            if (productId != null) {
                str = productId;
            }
            ((CompositeDisposable) this.a.getValue()).add(C0DXT.LIZ(userId2, str, i, C492101p6.LIZJ(this.f), 0).doOnError(new AConsumerS129S0100000_42((Function1) AFLambdaS356S0000000_4.get$arr$(117), 8)).subscribe());
            return;
        }
        if (source != PostSource.NOT_CLICK) {
            return;
        }
        ECBaseHostService eCBaseHostService = ECBaseHostService.INSTANCE;
        int i3 = eCBaseHostService.getIECSPService().getInt("comment_questionnaire_show_counts", 0) + 1;
        if (i3 >= i2) {
            CommentParams commentParams2 = this.b;
            if (commentParams2 == null || (userId = commentParams2.getUserId()) == null) {
                userId = "";
            }
            String productId2 = getProductId();
            if (productId2 != null) {
                str = productId2;
            }
            ((CompositeDisposable) this.a.getValue()).add(C0DXT.LIZ(userId, str, i, C492101p6.LIZJ(this.f), 2).doOnError(new AConsumerS129S0100000_42((Function1) AFLambdaS356S0000000_4.get$arr$(118), 8)).subscribe());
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
        C0DXT.LIZIZ(surveyId, 0, iOptInt, string, strOptString, C20564015Rz.LIZ("ecom_group_type", this.b), C20564015Rz.LIZ("source_method", this.b), C20564015Rz.LIZ("carrier_source", this.b), C20564015Rz.LIZ("store_type", this.b)).subscribe(new Observer<Object>() { // from class: X.15QF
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
                if (!z && (context = this.f7001t) != null) {
                    ECToast.INSTANCE.showToast(context, successString, null);
                }
            }
        });
    }
}
