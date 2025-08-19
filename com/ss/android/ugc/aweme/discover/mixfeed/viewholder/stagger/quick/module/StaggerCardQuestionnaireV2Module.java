package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module;

import X.C884050YfQ;
import X.C888990YnO;
import X.InterfaceC884080YfT;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class StaggerCardQuestionnaireV2Module extends SearchBaseUIModule implements InterfaceC884080YfT {
    public final DynamicDocument i;
    public final C888990YnO j;
    public ViewGroup k;
    public final C884050YfQ l;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StaggerCardQuestionnaireV2Module";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIJJLI() {
        EventCenter.unregisterJsEventSubscriber("closeFeedback", this.j);
        LJJIFFI();
    }

    public final void LJJIFFI() {
        Integer numValueOf;
        ViewGroup viewGroup;
        try {
            ViewGroup viewGroup2 = this.k;
            if (viewGroup2 != null && (numValueOf = Integer.valueOf(viewGroup2.getChildCount())) != null && numValueOf.intValue() > 0 && (viewGroup = this.k) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.vie.sta6.q.mod.StaggerCardQuestionnaireV2Module", "realCloseQuestionnaire", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        if (view instanceof ViewGroup) {
            this.k = (ViewGroup) view;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0YnO] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0YfQ] */
    public StaggerCardQuestionnaireV2Module(final String scene) {
        super(null, R.id.w_e_res_0x7f0a9856, null, null, 13);
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.i = null;
        this.j = new JsEventSubscriber() { // from class: X.0YnO
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "closeFeedback")) {
                    this.a.LJJIFFI();
                }
            }
        };
        final WeakReference weakReference = new WeakReference(this);
        this.l = new SearchCardBasePresenter(weakReference, scene) { // from class: X.0YfQ
            public final WeakReference<InterfaceC884080YfT> l;

            @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
            public final void Y(SearchCardStaggerModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                InterfaceC884080YfT interfaceC884080YfT = this.l.get();
                if (interfaceC884080YfT != null) {
                    interfaceC884080YfT.LJIIIZ(model);
                }
            }

            {
                Intrinsics.checkNotNullParameter(weakReference, "uiCallback");
                Intrinsics.checkNotNullParameter(scene, "scene");
                this.l = weakReference;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0063 A[Catch: all -> 0x00e0, PHI: r0
      0x0063: PHI (r0v9 com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument) = 
      (r0v8 com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument)
      (r0v30 com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument)
     binds: [B:19:0x0028, B:40:0x0061] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00e0, blocks: (B:4:0x0003, B:6:0x0007, B:11:0x0010, B:12:0x0012, B:14:0x0016, B:16:0x001a, B:18:0x0026, B:21:0x002c, B:23:0x0030, B:25:0x0036, B:27:0x003a, B:28:0x0042, B:30:0x0048, B:32:0x0053, B:37:0x005b, B:39:0x005f, B:44:0x006b, B:49:0x0074, B:51:0x0080, B:53:0x0087, B:54:0x008a, B:55:0x0091, B:57:0x00b8, B:58:0x00bc, B:60:0x00c7, B:62:0x00cb, B:64:0x00d1, B:67:0x00d9, B:41:0x0063, B:43:0x0067), top: B:73:0x0003 }] */
    @Override // X.InterfaceC884080YfT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel r13) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardQuestionnaireV2Module.LJIIIZ(com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel):void");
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
}
