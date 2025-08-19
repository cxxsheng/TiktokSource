package com.ss.android.ugc.aweme.tools.draftui.draftbox;

import X.C19781212Kx;
import X.C410370FwG;
import X.C425800Gg3;
import X.C425840Gg7;
import X.C425890GgC;
import X.C426860Ghl;
import Y.ACListenerS46S0100000_9;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.PageTrackNode;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.widget.ButtonSubTitleBar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment$refreshDraftList$1", f = "DraftBoxFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DraftBoxFragment$refreshDraftList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<BriefAwemeDraft> $data;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DraftBoxFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftBoxFragment$refreshDraftList$1(DraftBoxFragment draftBoxFragment, List<BriefAwemeDraft> list, Continuation<? super DraftBoxFragment$refreshDraftList$1> continuation) {
        super(2, continuation);
        this.this$0 = draftBoxFragment;
        this.$data = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DraftBoxFragment$refreshDraftList$1 draftBoxFragment$refreshDraftList$1 = new DraftBoxFragment$refreshDraftList$1(this.this$0, this.$data, continuation);
        draftBoxFragment$refreshDraftList$1.L$0 = obj;
        return draftBoxFragment$refreshDraftList$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment$refreshDraftList$1$1", f = "DraftBoxFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment$refreshDraftList$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<BriefAwemeDraft> $data;
        public final /* synthetic */ int $dataSize;
        public int label;
        public final /* synthetic */ DraftBoxFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, DraftBoxFragment draftBoxFragment, List<BriefAwemeDraft> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$dataSize = i;
            this.this$0 = draftBoxFragment;
            this.$data = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$dataSize, this.this$0, this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            C425800Gg3 c425800Gg3;
            boolean z;
            boolean z2;
            Integer numLIZJ;
            C425890GgC c425890GgCLIZ;
            Integer numLIZLLL;
            Integer numLIZLLL2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Lazy lazy = DraftMobUtils.LIZ;
                int i = this.$dataSize;
                if (this.this$0.w) {
                    str = "album_panel";
                } else if (C19781212Kx.LIZIZ) {
                    str = "click_save_draft";
                } else {
                    str = "personal_homepage";
                }
                DraftMobUtils.LJFF(i, str);
                DraftMobUtils.LJIIJJI(this.$dataSize);
                Ref.IntRef intRef = new Ref.IntRef();
                List<BriefAwemeDraft> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.$data);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                for (BriefAwemeDraft draft : mutableList) {
                    boolean z3 = draft instanceof AwemeDraft;
                    boolean z4 = true;
                    if (z3) {
                        intRef.element++;
                    }
                    Intrinsics.checkNotNullParameter(draft, "draft");
                    if (z3) {
                        AwemeDraft draft2 = (AwemeDraft) draft;
                        Intrinsics.checkNotNullParameter(draft2, "draft");
                        if (!draft2.LLJILJILJ() && draft2.LJJIJIL() != 1038) {
                            z4 = false;
                        }
                        c425800Gg3 = new C425800Gg3(z4, draft2.LLJILLL());
                    } else {
                        C425890GgC c425890GgCLIZ2 = draft.LIZ();
                        if (c425890GgCLIZ2 != null && (numLIZLLL2 = c425890GgCLIZ2.LIZLLL()) != null && numLIZLLL2.intValue() == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z || ((c425890GgCLIZ = draft.LIZ()) != null && (numLIZLLL = c425890GgCLIZ.LIZLLL()) != null && numLIZLLL.intValue() == 3)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        C425890GgC c425890GgCLIZ3 = draft.LIZ();
                        if (c425890GgCLIZ3 == null || (numLIZJ = c425890GgCLIZ3.LIZJ()) == null || !CollectionsKt__CollectionsKt.arrayListOf(1038, 1050, 1054, 1051, 1052, 1053, 1055, 1056, 1057, 1058, 1059, 1061).contains(Integer.valueOf(numLIZJ.intValue()))) {
                            z4 = false;
                        }
                        c425800Gg3 = new C425800Gg3(z2, z4);
                    }
                    arrayList.add(c425800Gg3);
                }
                int i2 = this.$dataSize;
                int i3 = intRef.element;
                DraftMobUtils.LIZ(i2 - i3, i3, i2);
                if (!this.this$0.u) {
                    DraftMobUtils.LJIIIIZZ(arrayList);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numValueOf;
        Object obj2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewInflate;
        ViewStub viewStub;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (this.this$0.c) {
                int size = this.$data.size();
                DraftMobUtils.LJIJ(size, this.this$0.F);
                DraftBoxFragment draftBoxFragment = this.this$0;
                if (!draftBoxFragment.D) {
                    String enterFrom = draftBoxFragment.getEnterFrom();
                    if (enterFrom == null) {
                        enterFrom = "error_refreshDraftList";
                    }
                    DraftBoxFragment draftBoxFragment2 = this.this$0;
                    DraftMobUtils.LJIIIZ(size, enterFrom, draftBoxFragment2.y, draftBoxFragment2.z);
                    this.this$0.D = true;
                }
                DraftBoxFragment draftBoxFragment3 = this.this$0;
                draftBoxFragment3.F = 0L;
                QmiHandler.removeCallbacks2(draftBoxFragment3.I, draftBoxFragment3.f13095J);
                DmtStatusView dmtStatusView = this.this$0.h;
                if (dmtStatusView != null) {
                    dmtStatusView.setVisibility(8);
                }
                int iLLLLLL = 0;
                if (C410370FwG.LIZ(this.$data) && this.this$0.getActivity() != null) {
                    DraftBoxFragment draftBoxFragment4 = this.this$0;
                    ButtonSubTitleBar buttonSubTitleBar = draftBoxFragment4.g;
                    if (buttonSubTitleBar != null) {
                        buttonSubTitleBar.getEndBtn().setVisibility(8);
                        buttonSubTitleBar.getTitleView().setVisibility(8);
                        buttonSubTitleBar.getSubTitleView().setVisibility(8);
                        buttonSubTitleBar.showDividerLine(false);
                    }
                    if (draftBoxFragment4.L == null) {
                        View view = draftBoxFragment4.K;
                        if (view != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gh1)) != null) {
                            viewInflate = viewStub.inflate();
                        } else {
                            viewInflate = null;
                        }
                        draftBoxFragment4.L = viewInflate;
                    }
                    View view2 = draftBoxFragment4.L;
                    if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.hm__res_0x7f0a3557)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS46S0100000_9(draftBoxFragment4, 46));
                    }
                }
                C425840Gg7 c425840Gg7 = this.this$0.A;
                if (c425840Gg7 != null) {
                    List<BriefAwemeDraft> list = this.$data;
                    Intrinsics.checkNotNullParameter(list, "list");
                    c425840Gg7.w = list;
                    c425840Gg7.LLLLLLLLL();
                }
                DraftBoxFragment draftBoxFragment5 = this.this$0;
                C425840Gg7 c425840Gg72 = draftBoxFragment5.A;
                if (c425840Gg72 != null && c425840Gg72.f3277m != null) {
                    PageTrackNode pageTrackNode = PageTrackNode.BOX;
                    if (c425840Gg72 != null) {
                        numValueOf = Integer.valueOf(c425840Gg72.LLLLLL());
                    } else {
                        numValueOf = null;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("disk_manage", draftBoxFragment5.u);
                        jSONObject.put("deep_clean", draftBoxFragment5.v);
                        jSONObject.put("page_hash", draftBoxFragment5.hashCode());
                        Result.m1866constructorimpl(jSONObject);
                        obj2 = jSONObject;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dra.dra4.dra54", "logBoxInfo", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        obj2 = objCreateFailure;
                    }
                    boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj2);
                    Object obj3 = obj2;
                    if (zM1872isFailureimpl) {
                        obj3 = null;
                    }
                    JSONObject jSONObject2 = (JSONObject) obj3;
                    if (jSONObject2 != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    C426860Ghl.LJ(pageTrackNode, numValueOf, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                DraftBoxFragment draftBoxFragment6 = this.this$0;
                C425840Gg7 c425840Gg73 = draftBoxFragment6.A;
                if (c425840Gg73 != null) {
                    iLLLLLL = c425840Gg73.LLLLLL();
                }
                draftBoxFragment6.IV(iLLLLLL);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(size, this.this$0, this.$data, null), 2, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
