package com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite;

import X.C1826830xWw;
import X.C414280G6d;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.inspire.model.InspireListResponse;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite.FavoriteGenericEffectViewModel$2$1$panelWrapper$1", f = "FavoriteGenericEffectViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class FavoriteGenericEffectViewModel$2$1$panelWrapper$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveDataWrapper<List<? extends GenericEffectPanelModel>>>, Object> {
    public final /* synthetic */ LiveDataWrapper<?> $wrapper;
    public int label;
    public final /* synthetic */ FavoriteGenericEffectViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoriteGenericEffectViewModel$2$1$panelWrapper$1(LiveDataWrapper<?> liveDataWrapper, FavoriteGenericEffectViewModel favoriteGenericEffectViewModel, Continuation<? super FavoriteGenericEffectViewModel$2$1$panelWrapper$1> continuation) {
        super(2, continuation);
        this.$wrapper = liveDataWrapper;
        this.this$0 = favoriteGenericEffectViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FavoriteGenericEffectViewModel$2$1$panelWrapper$1(this.$wrapper, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveDataWrapper<List<? extends GenericEffectPanelModel>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super LiveDataWrapper<List<GenericEffectPanelModel>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super LiveDataWrapper<List<GenericEffectPanelModel>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long longCursor;
        Object obj2;
        ArrayList arrayList;
        List<MaterialDetail> material;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LiveDataWrapper<?> liveDataWrapper = this.$wrapper;
            Object obj3 = null;
            if (!(liveDataWrapper instanceof LiveDataWrapper) || liveDataWrapper == null) {
                return null;
            }
            FavoriteGenericEffectViewModel favoriteGenericEffectViewModel = this.this$0;
            LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
            if (status == null) {
                return null;
            }
            int i = C414280G6d.LIZ[status.ordinal()];
            boolean hasMore = true;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    InspireListResponse inspireListResponse = (InspireListResponse) liveDataWrapper.LIZ;
                    if (inspireListResponse != null) {
                        longCursor = inspireListResponse.getLongCursor();
                    } else {
                        longCursor = 0;
                    }
                    Long lBoxLong = Boxing.boxLong(longCursor);
                    InspireListResponse inspireListResponse2 = (InspireListResponse) liveDataWrapper.LIZ;
                    if (inspireListResponse2 != null) {
                        hasMore = inspireListResponse2.getHasMore();
                    }
                    favoriteGenericEffectViewModel.o = TuplesKt.to(lBoxLong, Boxing.boxBoolean(hasMore));
                    try {
                        InspireListResponse inspireListResponse3 = (InspireListResponse) liveDataWrapper.LIZ;
                        if (inspireListResponse3 != null && (material = inspireListResponse3.getMaterial()) != null) {
                            arrayList = new ArrayList();
                            Iterator<T> it = material.iterator();
                            while (it.hasNext()) {
                                Object genericTemplate = ((MaterialDetail) it.next()).getGenericTemplate();
                                if (genericTemplate != null) {
                                    C1826830xWw c1826830xWw = new C1826830xWw(new GenericTemplate((CKGenericTemplateModel) GsonUtil.fromJson(GsonUtil.toJson(genericTemplate), CKGenericTemplateModel.class)));
                                    c1826830xWw.LJII = "favorite";
                                    arrayList.add(c1826830xWw);
                                }
                            }
                        } else {
                            arrayList = null;
                        }
                        Result.m1866constructorimpl(arrayList);
                        obj2 = arrayList;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ef.pa.fav3.FavoriteGenericEffectViewModel$2$1$panelWrapper$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        obj2 = objCreateFailure;
                    }
                    if (!Result.m1872isFailureimpl(obj2)) {
                        obj3 = obj2;
                    }
                    return LiveDataWrapper.LJ(obj3);
                }
                return LiveDataWrapper.LIZIZ(liveDataWrapper.LIZLLL);
            }
            return LiveDataWrapper.LIZJ();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
