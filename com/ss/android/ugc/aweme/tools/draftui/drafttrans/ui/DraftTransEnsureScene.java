package com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui;

import X.AbstractC693060R0j;
import X.C0MDT;
import X.C0XNL;
import X.C1382350ly2;
import X.C421540GYb;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftSenderTransDataHandler;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransState;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes24.dex */
public final class DraftTransEnsureScene extends AbstractC693060R0j {
    public ImageView b;
    public ImageView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public float g;
    public float h;

    @Override // X.AbstractC693060R0j
    public final void initListener() {
        TextView textView = this.f;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvEnsure");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransEnsureScene.initListener.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransEnsureScene$initListener$1$1", f = "DraftTransActivity.kt", i = {}, l = {706}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransEnsureScene$initListener$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C03831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public int label;
                public final /* synthetic */ DraftTransEnsureScene this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03831(DraftTransEnsureScene draftTransEnsureScene, Continuation<? super C03831> continuation) {
                    super(2, continuation);
                    this.this$0 = draftTransEnsureScene;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C03831(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i != 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        Context contextRequireSceneContext = this.this$0.requireSceneContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
                        this.label = 1;
                        if (DraftTransDialog.LIZJ(contextRequireSceneContext, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    this.this$0.LLJJIJIIJIL().gl1(true);
                    return Unit.INSTANCE;
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                anonymousClass1.getClass();
                DraftTransManager.LIZ().LIZJ(DraftTransEnsureScene.this.LLJJIJIIJIL().il1(), DraftTransEnsureScene.this.LLJJIJIIJIL().c);
                String simpleName = null;
                if (DraftTransEnsureScene.this.LLJJIJIIJIL().e) {
                    DraftTransViewModel draftTransViewModelLLJJIJIIJIL = DraftTransEnsureScene.this.LLJJIJIIJIL();
                    List<? extends AwemeDraft> list = draftTransViewModelLLJJIJIIJIL.s;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        AwemeDraft awemeDraft = (AwemeDraft) it.next();
                        String strLJJIII = awemeDraft.LJJIII();
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
                        arrayList.add(new C421540GYb(strLJJIII, awemeDraft.LIZLLL()));
                    }
                    DraftSenderTransDataHandler draftSenderTransDataHandler = draftTransViewModelLLJJIJIIJIL.x;
                    if (draftSenderTransDataHandler != null) {
                        draftSenderTransDataHandler.LJIIJ(arrayList);
                    }
                } else {
                    int i = C1382350ly2.LIZ[DraftTransEnsureScene.this.LLJJIJIIJIL().G.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                DraftTransEnsureScene.this.LLJJIJIIJIL().gl1(false);
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            BuildersKt__Builders_commonKt.launch$default(DraftTransEnsureScene.this.LLJJIJIIJIL().a, C0MDT.LIZ, null, new C03831(DraftTransEnsureScene.this, null), 2, null);
                        }
                    } else {
                        DraftTransEnsureScene.this.LLJJIJIIJIL().gl1(true);
                    }
                }
                DraftTransEnsureScene.this.LLJJJIL(false);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.ui.DraftTransEnsureScene$initListener$1", "com_ss_android_ugc_aweme_tools_draftui_drafttrans_ui_DraftTransEnsureScene$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // X.AbstractC693060R0j
    public final void LLJJJ() {
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL = LLJJIJIIJIL();
        DraftTransEnsureScene$observeViewModel$1 draftTransEnsureScene$observeViewModel$1 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransEnsureScene$observeViewModel$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftTransState) obj).getUpdateEnsureEnable();
            }
        };
        SubscriptionConfig subscriptionConfig = new SubscriptionConfig();
        subscriptionConfig.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, draftTransViewModelLLJJIJIIJIL, draftTransEnsureScene$observeViewModel$1, subscriptionConfig, new ALambdaS966S0100000_29(this, 48));
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL2 = LLJJIJIIJIL();
        DraftTransEnsureScene$observeViewModel$4 draftTransEnsureScene$observeViewModel$4 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransEnsureScene$observeViewModel$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftTransState) obj).getAllDraftMigrated();
            }
        };
        SubscriptionConfig subscriptionConfig2 = new SubscriptionConfig();
        subscriptionConfig2.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, draftTransViewModelLLJJIJIIJIL2, draftTransEnsureScene$observeViewModel$4, subscriptionConfig2, new ALambdaS953S0100000_16(this, 75));
    }

    @Override // X.AbstractC693060R0j
    public final void LLJJIJIL() {
        Context contextRequireSceneContext = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
        this.g = UIUtils.dip2Px(contextRequireSceneContext, 14.0f);
        Context contextRequireSceneContext2 = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext2, "requireSceneContext(...)");
        this.h = UIUtils.dip2Px(contextRequireSceneContext2, 85.0f);
        TextView textView = this.d;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCount");
            textView = null;
        }
        String string = requireSceneContext().getString(R.string.__res_0x7f112013);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(LLJJIJIIJIL().h.LIZIZ())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        if (LLJJIJIIJIL().e) {
            ImageView imageView = this.b;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivIcon");
                imageView = null;
            }
            imageView.setImageResource(R.drawable.__res_0x7f082760);
            ImageView imageView2 = this.c;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivIconArrow");
                imageView2 = null;
            }
            imageView2.setImageResource(R.drawable.__res_0x7f08275f);
            ImageView imageView3 = this.c;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivIconArrow");
                imageView3 = null;
            }
            imageView3.setTranslationY(this.g);
            TextView textView3 = this.f;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvEnsure");
            } else {
                textView2 = textView3;
            }
            textView2.setText(R.string.__res_0x7f112068);
        } else {
            ImageView imageView4 = this.b;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivIcon");
                imageView4 = null;
            }
            imageView4.setImageResource(R.drawable.__res_0x7f08275d);
            ImageView imageView5 = this.c;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivIconArrow");
                imageView5 = null;
            }
            imageView5.setImageResource(R.drawable.__res_0x7f08275c);
            ImageView imageView6 = this.c;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivIconArrow");
                imageView6 = null;
            }
            imageView6.setTranslationY(this.h);
            TextView textView4 = this.f;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvEnsure");
            } else {
                textView2 = textView4;
            }
            textView2.setText(R.string.__res_0x7f112059);
        }
        if (LLJJIJIIJIL().e) {
            LLJJJIL(true);
        } else {
            LLJJJIL(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJJIL(boolean r10) {
        /*
            r9 = this;
            android.widget.TextView r5 = r9.e
            r4 = 0
            if (r5 != 0) goto Lb
            java.lang.String r0 = "tvDevice"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r5 = r4
        Lb:
            java.lang.String r3 = "format(...)"
            r1 = 1
            java.lang.String r7 = "getString(...)"
            r6 = 0
            if (r10 == 0) goto L8d
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel r0 = r9.LLJJIJIIJIL()
            boolean r0 = r0.e
            if (r0 == 0) goto L5d
            android.content.Context r2 = r9.requireSceneContext()
            r0 = 2131828839(0x7f112067, float:1.929063E38)
            java.lang.String r8 = r2.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r7)
            r7 = 2
            java.lang.Object[] r2 = new java.lang.Object[r7]
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel r0 = r9.LLJJIJIIJIL()
            java.lang.String r0 = r0.b
            r2[r6] = r0
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel r0 = r9.LLJJIJIIJIL()
            X.0ly8 r0 = r0.h
            java.lang.String r0 = r0.LIZ()
            r2[r1] = r0
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r2, r7)
            java.lang.String r0 = java.lang.String.format(r8, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
        L4b:
            r5.setText(r0)
            android.widget.TextView r0 = r9.f
            if (r0 != 0) goto L5b
            java.lang.String r0 = "tvEnsure"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L57:
            r4.setEnabled(r10)
            return
        L5b:
            r4 = r0
            goto L57
        L5d:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel r0 = r9.LLJJIJIIJIL()
            boolean r0 = r0.e
            if (r0 != 0) goto Lf2
            android.content.Context r2 = r9.requireSceneContext()
            r0 = 2131828827(0x7f11205b, float:1.9290606E38)
            java.lang.String r8 = r2.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r7)
            java.lang.Object[] r2 = new java.lang.Object[r1]
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel r0 = r9.LLJJIJIIJIL()
            X.0ly8 r0 = r0.h
            java.lang.String r0 = r0.LIZ()
            r2[r6] = r0
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r2, r1)
            java.lang.String r0 = java.lang.String.format(r8, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            goto L4b
        L8d:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel r0 = r9.LLJJIJIIJIL()
            boolean r0 = r0.e
            if (r0 == 0) goto Lbf
            android.content.Context r2 = r9.requireSceneContext()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel r0 = r9.LLJJIJIIJIL()
            X.0ly8 r0 = r0.h
            java.lang.String r0 = r0.LIZ()
            r1[r6] = r0
            r0 = 2131828748(0x7f11200c, float:1.9290446E38)
            java.lang.String r1 = r2.getString(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r7)
            java.lang.Object[] r0 = new java.lang.Object[r6]
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r6)
            java.lang.String r0 = java.lang.String.format(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            goto L4b
        Lbf:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel r0 = r9.LLJJIJIIJIL()
            boolean r0 = r0.e
            if (r0 != 0) goto Lf2
            android.content.Context r2 = r9.requireSceneContext()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel r0 = r9.LLJJIJIIJIL()
            X.0ly8 r0 = r0.h
            java.lang.String r0 = r0.LIZ()
            r1[r6] = r0
            r0 = 2131828749(0x7f11200d, float:1.9290448E38)
            java.lang.String r1 = r2.getString(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r7)
            java.lang.Object[] r0 = new java.lang.Object[r6]
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r6)
            java.lang.String r0 = java.lang.String.format(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            goto L4b
        Lf2:
            java.lang.String r0 = ""
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransEnsureScene.LLJJJIL(boolean):void");
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.mwi);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.b = (ImageView) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.mwh);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.c = (ImageView) viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id._17k_res_0x7f0ab707);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.d = (TextView) viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id._17l_res_0x7f0ab708);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.e = (TextView) viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id._17m_res_0x7f0ab709);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.f = (TextView) viewRequireViewById5;
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dae, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
