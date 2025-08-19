package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module;

import X.C888980YnN;
import X.InterfaceC884060YfR;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.dragon.reader.lib.utils.RxUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardQuestionnairePresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class StaggerCardQuestionnaireModule extends SearchBaseUIModule implements InterfaceC884060YfR {
    public static final /* synthetic */ int o = 0;
    public final DynamicDocument i;
    public final String j;
    public final C888980YnN k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public final SearchCardQuestionnairePresenter f9465m;
    public LambdaSubscriber n;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIJ() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StaggerCardQuestionnaireModule";
    }

    @Override // X.InterfaceC884060YfR
    public final void LJIIJ() {
        LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.f9465m;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIJJLI() {
        EventCenter.unregisterJsEventSubscriber(this.j, this.k);
        LJJIFFI();
    }

    public final void LJJIFFI() {
        LambdaSubscriber lambdaSubscriber = this.n;
        if (lambdaSubscriber != null && !RxUtilsKt.LIZ(lambdaSubscriber)) {
            LambdaSubscriber lambdaSubscriber2 = this.n;
            if (lambdaSubscriber2 != null) {
                lambdaSubscriber2.dispose();
            }
            this.n = null;
        }
        LJJII();
    }

    public final void LJJII() {
        Integer numValueOf;
        try {
            ViewGroup viewGroup = this.l;
            if (viewGroup != null && (numValueOf = Integer.valueOf(viewGroup.getChildCount())) != null && numValueOf.intValue() > 0) {
                ViewGroup viewGroup2 = this.l;
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                }
                this.f9465m.c0();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.vie.sta6.q.mod.StaggerCardQuestionnaireModule", "realCloseQuestionnaire", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        if (view instanceof ViewGroup) {
            this.l = (ViewGroup) view;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0YnN] */
    public StaggerCardQuestionnaireModule(String scene) {
        super(null, R.id.c4g, null, null, 13);
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.i = null;
        this.j = "closeFeedback";
        this.k = new JsEventSubscriber() { // from class: X.0YnN
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), this.a.j)) {
                    this.a.LJJIFFI();
                }
            }
        };
        this.f9465m = new SearchCardQuestionnairePresenter(new WeakReference(this), scene);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d30ad);
        ViewGroup.LayoutParams layoutParams2 = viewLJIIZILJ.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.gravity = 80;
        }
        return viewLJIIZILJ;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x017e: INVOKE 
      (r1v2 ?? I:kotlin.jvm.internal.ALambdaS852S0100000_21)
      (r5 I:com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel)
      (r0 I:int)
     DIRECT call: kotlin.jvm.internal.ALambdaS852S0100000_21.<init>(com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel, int):void A[MD:(com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel, int):void (m)] (LINE:34013566), block:B:84:0x016f */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d A[Catch: all -> 0x016e, PHI: r0
      0x006d: PHI (r0v6 com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument) = 
      (r0v5 com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument)
      (r0v49 com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument)
     binds: [B:15:0x0032, B:36:0x006b] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x016e, blocks: (B:3:0x0009, B:5:0x0012, B:6:0x0016, B:8:0x001a, B:12:0x0024, B:14:0x002f, B:17:0x0036, B:19:0x003a, B:21:0x0040, B:23:0x0044, B:24:0x004c, B:26:0x0052, B:28:0x005d, B:33:0x0065, B:35:0x0069, B:40:0x0075, B:45:0x007e, B:47:0x0092, B:49:0x0099, B:50:0x009c, B:53:0x00b3, B:55:0x00e2, B:57:0x00e6, B:81:0x0163, B:62:0x00ef, B:63:0x00f1, B:65:0x00f5, B:67:0x00f9, B:69:0x0105, B:73:0x013b, B:75:0x0141, B:76:0x0147, B:78:0x0156, B:79:0x015a, B:37:0x006d, B:39:0x0071), top: B:86:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0156 A[Catch: all -> 0x016e, TryCatch #0 {all -> 0x016e, blocks: (B:3:0x0009, B:5:0x0012, B:6:0x0016, B:8:0x001a, B:12:0x0024, B:14:0x002f, B:17:0x0036, B:19:0x003a, B:21:0x0040, B:23:0x0044, B:24:0x004c, B:26:0x0052, B:28:0x005d, B:33:0x0065, B:35:0x0069, B:40:0x0075, B:45:0x007e, B:47:0x0092, B:49:0x0099, B:50:0x009c, B:53:0x00b3, B:55:0x00e2, B:57:0x00e6, B:81:0x0163, B:62:0x00ef, B:63:0x00f1, B:65:0x00f5, B:67:0x00f9, B:69:0x0105, B:73:0x013b, B:75:0x0141, B:76:0x0147, B:78:0x0156, B:79:0x015a, B:37:0x006d, B:39:0x0071), top: B:86:0x0009 }] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel] */
    @Override // X.InterfaceC884060YfR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C883340YeH r17, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel r18) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardQuestionnaireModule.LIZIZ(X.0YeH, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel):void");
    }
}
