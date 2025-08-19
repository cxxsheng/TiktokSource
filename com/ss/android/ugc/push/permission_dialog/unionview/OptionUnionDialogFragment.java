package com.ss.android.ugc.push.permission_dialog.unionview;

import X.C0HDD;
import X.C1111090euW;
import X.C15GR;
import X.C1740710vI2;
import X.InterfaceC20534015Gl;
import X.InterfaceC20534115Gm;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.permission.boot.GoogleCustomSysAlertDialogStatus;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.awemepushapi.PushGuideGroups;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import com.ss.android.ugc.push.permission_dialog.optionalview.PushGuideAdapter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes38.dex */
public final class OptionUnionDialogFragment extends GoogleUnionDialogFragment {
    public final String TAG = "OptionUnionDialogFragment";
    public View layoutContent;
    public PushGuideAdapter mAdapter;
    public RemoteImageView mPushAvatar;
    public DmtTextView mPushContent;
    public DmtTextView mPushHintTitle;
    public DmtTextView mPushTitle;
    public RecyclerView mRecyclerView;
    public PushGuideMessage pushGuideMessage;

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.BaseUnionDialogFragment
    public String getNotifyType() {
        return "default";
    }

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.GoogleUnionDialogFragment, com.ss.android.ugc.push.permission_dialog.unionview.BaseUnionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/push/permission_dialog/unionview/OptionUnionDialogFragment";
    }

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.GoogleUnionDialogFragment, com.ss.android.ugc.push.permission_dialog.unionview.BaseUnionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "OptionUnionDialogFragment";
    }

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.GoogleUnionDialogFragment
    public int getLayoutResource() {
        this.pushGuideMessage = getPushGuideParams().LIZIZ();
        return R.layout.__res_0x7f0d2c22;
    }

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.BaseUnionDialogFragment
    public void onNegativeClick() {
        InterfaceC20534015Gl interfaceC20534015GlLIZ;
        BaseUnionDialogFragment.reportDialogClose$default(this, false, 1, null);
        C15GR pushPermissionDialogAttr = getPushPermissionDialogAttr();
        if (pushPermissionDialogAttr != null && (interfaceC20534015GlLIZ = pushPermissionDialogAttr.LIZ()) != null) {
            interfaceC20534015GlLIZ.LIZ(this);
        }
        dismissAllowingStateLoss();
    }

    public final void setSelectionType() {
        String selectionType;
        PushGuideSelection pushGuideSelectionLLLLIL;
        HashMap<String, Object> dialogReportCommonData = getDialogReportCommonData();
        if (dialogReportCommonData != null) {
            PushGuideAdapter pushGuideAdapter = this.mAdapter;
            if (pushGuideAdapter == null || (pushGuideSelectionLLLLIL = pushGuideAdapter.LLLLIL()) == null || (selectionType = pushGuideSelectionLLLLIL.getSelectionType()) == null) {
                selectionType = "all";
            }
            dialogReportCommonData.put("selection_type", selectionType);
        }
    }

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.BaseUnionDialogFragment
    public void onPositiveClick() {
        PushGuideSelection pushGuideSelectionLLLLIL;
        String showReason;
        InterfaceC20534115Gm interfaceC20534115GmLIZJ;
        InterfaceC20534115Gm interfaceC20534115GmLIZJ2;
        PushGuideAdapter pushGuideAdapter = this.mAdapter;
        if (pushGuideAdapter != null && (pushGuideSelectionLLLLIL = pushGuideAdapter.LLLLIL()) != null) {
            PushGuideMessage pushGuideMessage = this.pushGuideMessage;
            if (pushGuideMessage != null) {
                showReason = pushGuideMessage.getShowReason();
            } else {
                showReason = null;
            }
            setUserSetting(showReason, pushGuideSelectionLLLLIL.getActionMapCompat());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String selectionType = pushGuideSelectionLLLLIL.getSelectionType();
            if (selectionType == null) {
                selectionType = "";
            }
            linkedHashMap.put("selectionType", selectionType);
            C15GR pushPermissionDialogAttr = getPushPermissionDialogAttr();
            if (pushPermissionDialogAttr != null && (interfaceC20534115GmLIZJ2 = pushPermissionDialogAttr.LIZJ()) != null) {
                interfaceC20534115GmLIZJ2.LIZIZ(this, linkedHashMap);
            }
            C15GR pushPermissionDialogAttr2 = getPushPermissionDialogAttr();
            if (pushPermissionDialogAttr2 != null && (interfaceC20534115GmLIZJ = pushPermissionDialogAttr2.LIZJ()) != null) {
                interfaceC20534115GmLIZJ.LIZ(this);
            }
            reportPositiveBtnClick();
            if (C0HDD.LIZJ(C1740710vI2.LIZJ())) {
                reportPermissionOpen();
            }
            handlePermissionGranted();
            dismissAllowingStateLoss();
        }
    }

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.GoogleUnionDialogFragment
    public void setViewToCustomDialogView(View originAppDialogView) {
        Intrinsics.checkNotNullParameter(originAppDialogView, "originAppDialogView");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.u8__res_0x7f0a8b0e);
        CharSequence mCustomSysDialogTitle = getMCustomSysDialogTitle();
        if (mCustomSysDialogTitle == null) {
            mCustomSysDialogTitle = textView.getText();
        }
        textView.setText(mCustomSysDialogTitle);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.scd)).setText(getPushGuideParams().getContent());
    }

    @DebugMetadata(c = "com.ss.android.ugc.push.permission_dialog.unionview.OptionUnionDialogFragment$setUserSetting$1", f = "OptionUnionDialogFragment.kt", i = {0}, l = {184, 187}, m = "invokeSuspend", n = {"map"}, s = {"L$1"})
    /* renamed from: com.ss.android.ugc.push.permission_dialog.unionview.OptionUnionDialogFragment$setUserSetting$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Map<String, Integer> $pushGuideActions;
        public Object L$0;
        public Object L$1;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Map<String, Integer> map, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$pushGuideActions = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$pushGuideActions, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r7.label
                r4 = 2
                r3 = 0
                r2 = 1
                if (r0 == 0) goto L4d
                if (r0 == r2) goto L43
                if (r0 != r4) goto L77
                java.lang.Object r6 = r7.L$1
                java.util.Iterator r6 = (java.util.Iterator) r6
                java.lang.Object r2 = r7.L$0
                kotlin.ResultKt.throwOnFailure(r8)
            L18:
                boolean r0 = r6.hasNext()
                if (r0 == 0) goto L7f
                java.lang.Object r3 = r6.next()
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller$PushPermissionInterface r0 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller.LIZ
                java.lang.Object r1 = r3.getKey()
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r0 = r3.getValue()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                r7.L$0 = r2
                r7.L$1 = r6
                r7.label = r4
                java.lang.Object r0 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller.LIZIZ(r0, r1, r7)
                if (r0 != r5) goto L18
                return r5
            L43:
                java.lang.Object r1 = r7.L$1
                java.util.Map r1 = (java.util.Map) r1
                java.lang.Object r2 = r7.L$0
                kotlin.ResultKt.throwOnFailure(r8)
                goto L66
            L4d:
                kotlin.ResultKt.throwOnFailure(r8)
                java.util.Map<java.lang.String, java.lang.Integer> r1 = r7.$pushGuideActions
                if (r1 == 0) goto L7f
                com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller$PushPermissionInterface r0 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller.LIZ
                r7.L$0 = r1
                r7.L$1 = r1
                r7.label = r2
                java.lang.String r0 = "receive_push_range"
                java.lang.Object r8 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller.LIZIZ(r3, r0, r7)
                if (r8 != r5) goto L65
                return r5
            L65:
                r2 = r1
            L66:
                com.ss.android.ugc.aweme.base.api.BaseResponse r8 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r8
                if (r8 == 0) goto L7f
                int r0 = r8.error_code
                if (r0 != 0) goto L7f
                java.util.Set r0 = r1.entrySet()
                java.util.Iterator r6 = r0.iterator()
                goto L18
            L77:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L7f:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.push.permission_dialog.unionview.OptionUnionDialogFragment.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.GoogleUnionDialogFragment
    public void initCustomView(View rootView) {
        List<PushGuideSelection> selections;
        String selectionTitle;
        List<PushGuideSelection> selections2;
        PushGuideGroups pushGuideGroups;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.lal);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.layoutContent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u95);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mPushTitle = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u8n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mPushContent = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u7__res_0x7f0a8ae6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.mPushAvatar = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u8__res_0x7f0a8b0e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.mPushHintTitle = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u91);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.mRecyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        PushGuideMessage pushGuideMessage = this.pushGuideMessage;
        RecyclerView recyclerView = null;
        if (pushGuideMessage != null) {
            selections = pushGuideMessage.getSelections();
        } else {
            selections = null;
        }
        this.mAdapter = new PushGuideAdapter(selections);
        setSelectionType();
        PushGuideMessage pushGuideMessage2 = this.pushGuideMessage;
        if (pushGuideMessage2 != null && (selections2 = pushGuideMessage2.getSelections()) != null) {
            Iterator<PushGuideSelection> it = selections2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                PushGuideSelection next = it.next();
                if (next.getSelected() == 1) {
                    List<PushGuideGroups> pushGroups = next.getPushGroups();
                    if (pushGroups != null && (pushGuideGroups = pushGroups.get(0)) != null) {
                        DmtTextView dmtTextView = this.mPushTitle;
                        if (dmtTextView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mPushTitle");
                            dmtTextView = null;
                        }
                        dmtTextView.setText(pushGuideGroups.getPushTitle());
                        DmtTextView dmtTextView2 = this.mPushContent;
                        if (dmtTextView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mPushContent");
                            dmtTextView2 = null;
                        }
                        dmtTextView2.setText(pushGuideGroups.getPushContent());
                        C1111090euW.LIZ(pushGuideGroups.getAvatarUrl(), new ALambdaS979S0100000_42(this, 72));
                    }
                }
            }
        }
        PushGuideAdapter pushGuideAdapter = this.mAdapter;
        if (pushGuideAdapter != null) {
            pushGuideAdapter.c = new ALambdaS515S0200000_42(this, rootView, 98);
        }
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(rootView.getContext(), 1, false));
        RecyclerView recyclerView3 = this.mRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(this.mAdapter);
        DmtTextView dmtTextView3 = this.mPushHintTitle;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPushHintTitle");
            dmtTextView3 = null;
        }
        PushGuideMessage pushGuideMessage3 = this.pushGuideMessage;
        if (pushGuideMessage3 != null) {
            selectionTitle = pushGuideMessage3.getSelectionTitle();
        } else {
            selectionTitle = null;
        }
        dmtTextView3.setText(selectionTitle);
        GoogleCustomSysAlertDialogStatus googleDialogStatus = getGoogleDialogStatus();
        if (googleDialogStatus != null && !googleDialogStatus.supportClickListener) {
            RecyclerView recyclerView4 = this.mRecyclerView;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            } else {
                recyclerView = recyclerView4;
            }
            recyclerView.setVisibility(8);
        }
    }

    private final void setUserSetting(String str, Map<String, Integer> map) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(map, null), 3, null);
    }
}
