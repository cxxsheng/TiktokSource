package com.ss.android.ugc.aweme.common.circle;

import X.C1250004o3;
import X.C2360411HLg;
import X.C378740EmL;
import X.C380960Epv;
import X.C381320EqV;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.socialrelation.pack.PackScene;
import com.ss.android.ugc.aweme.socialrelation.pack.core.PackPageLoader;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes23.dex */
public final class FamiliarRelationDebugFragment extends DialogFragment implements SceneInterface {
    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/common/circle/FamiliarRelationDebugFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FamiliarRelationDebugFragment";
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.util.List<java.lang.String>, java.lang.Boolean> getInputIds() {
        /*
            r9 = this;
            android.view.View r1 = r9.getView()
            r8 = 0
            if (r1 == 0) goto L5c
            r0 = 2131375110(0x7f0a3406, float:1.8370358E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.EditText r3 = (android.widget.EditText) r3
        L10:
            android.view.View r1 = r9.getView()
            r5 = 0
            if (r1 == 0) goto L5a
            r0 = 2131368232(0x7f0a1928, float:1.8356408E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.CompoundButton r0 = (android.widget.CompoundButton) r0
            if (r0 == 0) goto L5a
            boolean r0 = r0.isChecked()
            r2 = 1
            if (r0 != r2) goto L5a
        L29:
            if (r3 == 0) goto L37
            android.text.Editable r0 = r3.getText()
            if (r0 == 0) goto L37
            java.lang.String r3 = r0.toString()
            if (r3 != 0) goto L39
        L37:
            java.lang.String r3 = ""
        L39:
            r0 = 2
            java.lang.String r1 = ","
            boolean r0 = kotlin.text.StringsKt.contains$default(r3, r1, r5, r0, r8)
            if (r0 == 0) goto L55
            java.lang.String[] r4 = new java.lang.String[]{r1}
            r7 = 6
            r6 = r5
            java.util.List r1 = kotlin.text.StringsKt.split$default(r3, r4, r5, r6, r7, r8)
        L4c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        L55:
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r3)
            goto L4c
        L5a:
            r2 = 0
            goto L29
        L5c:
            r3 = r8
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.circle.FamiliarRelationDebugFragment.getInputIds():kotlin.Pair");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120786);
    }

    private final void addBtn(C1250004o3 c1250004o3) {
        ViewGroup viewGroup;
        Button button = new Button(getContext());
        button.setText(c1250004o3.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(c1250004o3, this, 1709));
        View view = getView();
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pp__res_0x7f0a689c);
        } else {
            viewGroup = null;
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        if (viewGroup != null) {
            viewGroup.addView(button, layoutParams);
        }
    }

    private final void initAbFilter(final View view) {
        CompoundButton compoundButton;
        EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hew);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.clu);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(this, editText, 395));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cij);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.common.circle.FamiliarRelationDebugFragment.initAbFilter.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AnonymousClass2.class.getName());
                        LIZ(this, view2);
                    }
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.common.circle.FamiliarRelationDebugFragment$initAbFilter$2$1", f = "FamiliarRelationDebugFragment.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.common.circle.FamiliarRelationDebugFragment$initAbFilter$2$1, reason: invalid class name */
                /* loaded from: classes45.dex */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ C378740EmL $netParam;
                    public int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(C378740EmL c378740EmL, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$netParam = c378740EmL;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.$netParam, continuation);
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
                            IMContactAdaptDataLayer iMContactAdaptDataLayerLJ = IMProxy.get().getContactService().LJ();
                            C378740EmL c378740EmL = this.$netParam;
                            this.label = 1;
                            if (iMContactAdaptDataLayerLJ.LIZJ(c378740EmL, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:9:0x0048  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(com.ss.android.ugc.aweme.common.circle.FamiliarRelationDebugFragment.AnonymousClass2 r11, android.view.View r12) {
                    /*
                        android.view.View r1 = r1
                        if (r1 == 0) goto L48
                        r0 = 2131368207(0x7f0a190f, float:1.8356358E38)
                        android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                        android.widget.CompoundButton r0 = (android.widget.CompoundButton) r0
                        if (r0 == 0) goto L48
                        boolean r0 = r0.isChecked()
                        r3 = 1
                        if (r0 != r3) goto L48
                    L16:
                        com.ss.android.ugc.aweme.common.circle.FamiliarRelationDebugFragment r0 = r2
                        kotlin.Pair r0 = r0.getInputIds()
                        java.lang.Object r2 = r0.getFirst()
                        java.util.List r2 = (java.util.List) r2
                        java.lang.Object r0 = r0.getSecond()
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r1 = r0.booleanValue()
                        com.ss.android.ugc.aweme.common.circle.FamiliarRelationDebugFragment$initAbFilter$2$netParam$1 r0 = new com.ss.android.ugc.aweme.common.circle.FamiliarRelationDebugFragment$initAbFilter$2$netParam$1
                        r0.<init>()
                        X.0EmL r0 = X.C381040Eq3.LIZ(r0)
                        kotlinx.coroutines.GlobalScope r5 = kotlinx.coroutines.GlobalScope.INSTANCE
                        kotlinx.coroutines.CoroutineDispatcher r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
                        r7 = 0
                        com.ss.android.ugc.aweme.common.circle.FamiliarRelationDebugFragment$initAbFilter$2$1 r8 = new com.ss.android.ugc.aweme.common.circle.FamiliarRelationDebugFragment$initAbFilter$2$1
                        r4 = 0
                        r8.<init>(r0, r7)
                        r9 = 2
                        r10 = r7
                        kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
                        goto L4a
                    L48:
                        r3 = 0
                        goto L16
                    L4a:
                        X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L96
                        boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L96
                        if (r0 == 0) goto La2
                        X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L96
                        boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L96
                        if (r0 == 0) goto La2
                        java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L96
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L96
                        r2.<init>()     // Catch: java.lang.Exception -> L96
                        long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L96
                        r2.append(r0)     // Catch: java.lang.Exception -> L96
                        java.lang.String r0 = ",2,"
                        r2.append(r0)     // Catch: java.lang.Exception -> L96
                        java.lang.String r0 = r11.toString()     // Catch: java.lang.Exception -> L96
                        r2.append(r0)     // Catch: java.lang.Exception -> L96
                        r1 = 44
                        r2.append(r1)     // Catch: java.lang.Exception -> L96
                        if (r12 == 0) goto L83
                        java.lang.Class r0 = r12.getClass()     // Catch: java.lang.Exception -> L96
                        java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> L96
                    L83:
                        r2.append(r4)     // Catch: java.lang.Exception -> L96
                        r2.append(r1)     // Catch: java.lang.Exception -> L96
                        r2.append(r3)     // Catch: java.lang.Exception -> L96
                        java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L96
                        X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L96
                        r0.LIZ(r1)     // Catch: java.lang.Exception -> L96
                        return
                    L96:
                        r4 = move-exception
                        java.lang.String r3 = "c.s.a.u.aw.com.ci.FamiliarRelationDebugFragment$initAbFilter$2"
                        java.lang.String r2 = "com_ss_android_ugc_aweme_common_circle_FamiliarRelationDebugFragment$initAbFilter$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    La2:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.circle.FamiliarRelationDebugFragment.AnonymousClass2.LIZ(com.ss.android.ugc.aweme.common.circle.FamiliarRelationDebugFragment$initAbFilter$2, android.view.View):void");
                }
            });
        }
        if (view != null && (compoundButton = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c82)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(compoundButton, new CompoundButton.OnCheckedChangeListener() { // from class: X.055G
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton2, boolean z) {
                    PackPageLoader.LJIIIZ = z;
                }
            });
            compoundButton.setChecked(PackPageLoader.LJIIIZ);
        }
    }

    public final void loadIMUser(String str) {
        if (str == null) {
            return;
        }
        Pair<List<String>, Boolean> inputIds = getInputIds();
        C381320EqV<IMUser> c381320EqVLIZLLL = RelationService.INSTANCE.imContactService().LIZLLL(new C380960Epv(PackScene.IM, "rel", inputIds.getFirst(), inputIds.getSecond().booleanValue()));
        new StringBuilder(c381320EqVLIZLLL.toString());
        if (!c381320EqVLIZLLL.LIZJ.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("filter:");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(c381320EqVLIZLLL.LIZJ, null, null, null, 0, null, AFLambdaS354S0000000_2.get$arr$(114), 31, null));
            StringBuilderCache.release(sb);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DuxSwitch duxSwitch = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zq__res_0x7f0aa7ce);
        if (duxSwitch != null) {
            C2360411HLg.LIZIZ.LJII().LIZ();
            duxSwitch.setChecked(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(duxSwitch, new CompoundButton.OnCheckedChangeListener() { // from class: X.055F
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    C2360411HLg.LIZIZ.LJII().LIZIZ();
                }
            });
        }
        initAbFilter(view);
        Iterator<T> it = RelationService.INSTANCE.debugService().LIZ(this).iterator();
        while (it.hasNext()) {
            addBtn((C1250004o3) it.next());
        }
        SocialRelationDebugView socialRelationDebugView = (SocialRelationDebugView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_z_res_0x7f0ac42e);
        if (socialRelationDebugView != null) {
            socialRelationDebugView.LIZ(0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(socialRelationDebugView, R.id.vwo);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(socialRelationDebugView, 1710));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(socialRelationDebugView, R.id.cmn);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(socialRelationDebugView, this, 396));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(socialRelationDebugView, R.id.cmm);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS16S0200000_2(socialRelationDebugView, this, 397));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(socialRelationDebugView, R.id.cmk);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS16S0200000_2(socialRelationDebugView, this, 398));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(socialRelationDebugView, R.id.cml);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS16S0200000_2(socialRelationDebugView, this, 399));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(socialRelationDebugView, R.id.cmq);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ACListenerS16S0200000_2(socialRelationDebugView, this, 400));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(socialRelationDebugView, R.id.cmo);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new ACListenerS16S0200000_2(socialRelationDebugView, this, 401));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(socialRelationDebugView, R.id.cm1);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, new ACListenerS16S0200000_2(socialRelationDebugView, this, 402));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d106e, viewGroup, false);
    }
}
