package com.ss.android.ugc.aweme.comment.keyboard.refactor.multi;

import X.AbstractC1049740dJZ;
import X.C1036960cyx;
import X.C1044620dBJ;
import X.C1049600dJL;
import X.C1049760dJb;
import X.C1055690dTA;
import X.C1063160dfD;
import X.InterfaceC1036970cyy;
import X.InterfaceC1049520dJD;
import android.widget.LinearLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.keyboard.refactor.multi.MultiPanelModule$initView$3", f = "MultiPanelModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class MultiPanelModule$initView$3 extends SuspendLambda implements Function2<C1063160dfD<AbstractC1049740dJZ>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MultiPanelModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiPanelModule$initView$3(MultiPanelModule multiPanelModule, Continuation<? super MultiPanelModule$initView$3> continuation) {
        super(2, continuation);
        this.this$0 = multiPanelModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MultiPanelModule$initView$3 multiPanelModule$initView$3 = new MultiPanelModule$initView$3(this.this$0, continuation);
        multiPanelModule$initView$3.L$0 = obj;
        return multiPanelModule$initView$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1063160dfD<AbstractC1049740dJZ> c1063160dfD, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1063160dfD, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        C1049600dJL c1049600dJLMd;
        String uid;
        User userLIZIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1063160dfD c1063160dfD = (C1063160dfD) this.L$0;
            String str = null;
            if (c1063160dfD != null) {
                obj2 = c1063160dfD.LIZ;
            } else {
                obj2 = null;
            }
            if (Intrinsics.areEqual(obj2, C1049760dJb.LIZ)) {
                MultiPanelModule multiPanelModule = this.this$0;
                InterfaceC1049520dJD interfaceC1049520dJD = multiPanelModule.e.B;
                if (interfaceC1049520dJD != null && (c1049600dJLMd = interfaceC1049520dJD.md()) != null && c1049600dJLMd.LIZ()) {
                    FadeImageView fadeImageView = multiPanelModule.f8993m;
                    if (fadeImageView != null) {
                        fadeImageView.setVisibility(0);
                    }
                    C1055690dTA c1055690dTA = multiPanelModule.e;
                    int i = c1055690dTA.p;
                    if (i != 1 && i != 2 && i != 3) {
                        CommentRoot<?> commentRoot = c1055690dTA.d;
                        String str2 = c1055690dTA.q;
                        if (str2 == null || !str2.equals("comment_fragment_preload")) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                            if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
                                uid = userLIZIZ.getUid();
                            } else {
                                uid = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("author_id", uid);
                            if (commentRoot != null) {
                                str = commentRoot.LIZ;
                            }
                            eventMapBuilderNewBuilder.appendParam("group_id", str);
                            if (commentRoot != null) {
                                commentRoot.LIZIZ();
                            }
                            eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_plus_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobMultiButtonShow", "(Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/String;)V", ProfileManager.VERSION);
                        }
                    }
                    C1036960cyx c1036960cyx = InterfaceC1036970cyy.c0;
                    C1055690dTA c1055690dTA2 = multiPanelModule.e;
                    c1036960cyx.getClass();
                    InterfaceC1036970cyy interfaceC1036970cyyLIZ = C1036960cyx.LIZ(c1055690dTA2);
                    if (interfaceC1036970cyyLIZ != null) {
                        interfaceC1036970cyyLIZ.oL();
                    }
                    multiPanelModule.updateVisibility(multiPanelModule.e.k);
                } else {
                    FadeImageView fadeImageView2 = multiPanelModule.f8993m;
                    if (fadeImageView2 != null) {
                        fadeImageView2.setVisibility(8);
                    }
                    LinearLayout linearLayout = multiPanelModule.n;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
