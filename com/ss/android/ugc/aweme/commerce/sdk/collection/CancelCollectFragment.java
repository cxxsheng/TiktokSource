package com.ss.android.ugc.aweme.commerce.sdk.collection;

import X.C20627315gq;
import X.C20627515gs;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CancelCollectFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CancelCollectFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C20627315gq Companion = new C20627315gq();
    public BottomSheetBehavior<FrameLayout> behavior;
    public Function1<? super String, Unit> itemDeleteCallback;
    public C20627515gs params;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/collection/CancelCollectFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CancelCollectFragment";
    }

    public final Function1<String, Unit> getItemDeleteCallback() {
        return this.itemDeleteCallback;
    }

    public final C20627515gs getParams() {
        return this.params;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030 A[PHI: r3
      0x0030: PHI (r3v7 java.lang.String) = (r3v0 java.lang.String), (r3v8 java.lang.String) binds: [B:7:0x002a, B:9:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0033 A[PHI: r3 r4
      0x0033: PHI (r3v1 java.lang.String) = (r3v7 java.lang.String), (r3v8 java.lang.String) binds: [B:11:0x0031, B:9:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r4v0 java.lang.String) = (r4v6 java.lang.String), (r4v7 java.lang.String) binds: [B:11:0x0031, B:9:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037 A[PHI: r3 r4
      0x0037: PHI (r3v6 java.lang.String) = (r3v1 java.lang.String), (r3v7 java.lang.String) binds: [B:13:0x0035, B:11:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0037: PHI (r4v5 java.lang.String) = (r4v0 java.lang.String), (r4v6 java.lang.String) binds: [B:13:0x0035, B:11:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a A[PHI: r3 r4 r5
      0x003a: PHI (r3v5 java.lang.String) = (r3v1 java.lang.String), (r3v6 java.lang.String) binds: [B:13:0x0035, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x003a: PHI (r4v4 java.lang.String) = (r4v0 java.lang.String), (r4v5 java.lang.String) binds: [B:13:0x0035, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x003a: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String) binds: [B:13:0x0035, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b A[PHI: r3 r4 r5
      0x008b: PHI (r3v2 java.lang.String) = (r3v5 java.lang.String), (r3v6 java.lang.String) binds: [B:17:0x003c, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x008b: PHI (r4v1 java.lang.String) = (r4v4 java.lang.String), (r4v5 java.lang.String) binds: [B:17:0x003c, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x008b: PHI (r5v1 java.lang.String) = (r5v3 java.lang.String), (r5v4 java.lang.String) binds: [B:17:0x003c, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c A[PHI: r3
      0x002c: PHI (r3v8 java.lang.String) = (r3v0 java.lang.String), (r3v9 java.lang.String) binds: [B:7:0x002a, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void deleteCollectedProduct() {
        /*
            r9 = this;
            X.15gt r0 = com.ss.android.ugc.aweme.commerce.sdk.collection.CollectCancelApi.LIZ
            r0.getClass()
            r7 = 0
            com.bytedance.ies.ugc.aweme.network.IRetrofitFactory r1 = com.bytedance.ies.ugc.aweme.network.RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(r7)
            java.lang.String r0 = "https://ecom.snssdk.com/"
            com.bytedance.ies.ugc.aweme.network.IRetrofit r1 = r1.create(r0)
            java.lang.Class<com.ss.android.ugc.aweme.commerce.sdk.collection.CollectCancelApi> r0 = com.ss.android.ugc.aweme.commerce.sdk.collection.CollectCancelApi.class
            java.lang.Object r1 = r1.create(r0)
            java.lang.String r0 = "create(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.commerce.sdk.collection.CollectCancelApi r1 = (com.ss.android.ugc.aweme.commerce.sdk.collection.CollectCancelApi) r1
            java.lang.String r2 = "0"
            X.15gs r0 = r9.params
            java.lang.String r8 = ""
            if (r0 == 0) goto L29
            java.lang.String r3 = r0.LJFF
            if (r3 != 0) goto L2c
        L29:
            r3 = r8
            if (r0 == 0) goto L30
        L2c:
            java.lang.String r4 = r0.LJI
            if (r4 != 0) goto L33
        L30:
            r4 = r8
            if (r0 == 0) goto L37
        L33:
            java.lang.String r5 = r0.LJII
            if (r5 != 0) goto L3a
        L37:
            r5 = r8
            if (r0 == 0) goto L8b
        L3a:
            java.lang.Integer r0 = r0.LJIIIIZZ
            if (r0 == 0) goto L8b
            int r6 = r0.intValue()
        L42:
            X.15gs r0 = r9.params
            if (r0 == 0) goto L4e
            java.lang.Integer r0 = r0.LIZ
            if (r0 == 0) goto L4e
            int r7 = r0.intValue()
        L4e:
            X.15gs r0 = r9.params
            if (r0 == 0) goto L57
            java.lang.String r0 = r0.LIZIZ
            if (r0 == 0) goto L57
            r8 = r0
        L57:
            io.reactivex.Observable r1 = r1.cancelCollectProduct(r2, r3, r4, r5, r6, r7, r8)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r4 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS926S0100000_42 r1 = new kotlin.jvm.internal.ALambdaS926S0100000_42
            r0 = 169(0xa9, float:2.37E-43)
            r1.<init>(r9, r0)
            Y.AConsumerS129S0100000_42 r3 = new Y.AConsumerS129S0100000_42
            r0 = 41
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS926S0100000_42 r2 = new kotlin.jvm.internal.ALambdaS926S0100000_42
            r0 = 170(0xaa, float:2.38E-43)
            r2.<init>(r9, r0)
            Y.AConsumerS129S0100000_42 r1 = new Y.AConsumerS129S0100000_42
            r0 = 41
            r1.<init>(r2, r0)
            r4.subscribe(r3, r1)
            return
        L8b:
            r6 = 0
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.collection.CancelCollectFragment.deleteCollectedProduct():void");
    }

    public final void setItemDeleteCallback(Function1<? super String, Unit> function1) {
        this.itemDeleteCallback = function1;
    }

    public final void setParams(C20627515gs c20627515gs) {
        this.params = c20627515gs;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1206c8);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0WqM
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                    View viewFindViewById = ((AppCompatDialog) dialogInterface).findViewById(R.id.ehu);
                    if (viewFindViewById != null) {
                        viewFindViewById.getLayoutParams().height = C047S.LIZ(120);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, viewFindViewById.getLayoutParams());
                        CancelCollectFragment cancelCollectFragment = this.a;
                        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                        bottomSheetBehaviorFrom.setPeekHeight(C047S.LIZ(120));
                        bottomSheetBehaviorFrom.setSkipCollapsed(true);
                        bottomSheetBehaviorFrom.setHideable(false);
                        cancelCollectFragment.behavior = bottomSheetBehaviorFrom;
                    }
                }
            });
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new FixedDialog(context, getTheme());
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) {
        Activity currentActivity;
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            List<Fragment> fragments = manager.getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            Fragment fragment = (Fragment) CollectionsKt___CollectionsKt.lastOrNull((List) fragments);
            if ((!(fragment instanceof CancelCollectFragment) || !((CancelCollectFragment) fragment).isVisible()) && (currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity()) != null && !currentActivity.isFinishing()) {
                super.showNow(manager, str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.can17", "snow", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a5  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r17, android.os.Bundle r18) {
        /*
            r16 = this;
            java.lang.String r0 = "view"
            r1 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r0 = r18
            r4 = r16
            super.onViewCreated(r1, r0)
            r0 = 2131367003(0x7f0a145b, float:1.8353916E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            r0 = 2131367470(0x7f0a162e, float:1.8354863E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            Y.ACListenerS72S0100000_35 r1 = new Y.ACListenerS72S0100000_35
            r0 = 31
            r1.<init>(r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r1)
            Y.ACListenerS72S0100000_35 r1 = new Y.ACListenerS72S0100000_35
            r0 = 32
            r1.<init>(r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            X.15gs r0 = r4.params
            r6 = 0
            if (r0 == 0) goto La8
            java.lang.String r8 = r0.LJIIJJI
            java.lang.String r2 = r0.LIZIZ
            java.lang.Integer r7 = r0.LIZ
            java.lang.Boolean r5 = r0.LIZLLL
            java.lang.Integer r6 = r0.LIZJ
        L3f:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r9 = "collect_list_delete_show"
            java.lang.String r1 = "EVENT_ORIGIN_FEATURE"
            java.lang.String r0 = "TEMAI"
            r4.appendParam(r1, r0)
            java.lang.String r1 = "page_name"
            java.lang.String r0 = "collect_list_page"
            r4.appendParam(r1, r0)
            X.C20626715gk.LIZ(r4, r2, r7)
            r3 = 0
            if (r8 == 0) goto L5f
            int r0 = r8.length()
            if (r0 != 0) goto L61
        L5f:
            java.lang.String r8 = "personal_homepage"
        L61:
            java.lang.String r0 = "previous_page"
            r4.appendParam(r0, r8)
            r2 = 5
            if (r7 == 0) goto La5
            int r1 = r7.intValue()
            r0 = 3
            if (r1 == r0) goto La2
            int r1 = r7.intValue()
            r0 = 4
            if (r1 == r0) goto La2
            int r0 = r7.intValue()
            if (r0 != r2) goto La5
            java.lang.String r1 = "ecom_tag"
        L7f:
            java.lang.String r0 = "product_type"
            r4.appendParam(r0, r1)
            if (r7 == 0) goto L8d
            int r0 = r7.intValue()
            if (r0 != r2) goto L8d
            r3 = 1
        L8d:
            X.C20626715gk.LIZIZ(r4, r5, r6, r3)
            java.util.Map r10 = r4.builder()
            java.lang.String r11 = "com.ss.android.ugc.aweme.commerce.sdk.collection.MobUtils"
            java.lang.String r12 = "com.ss.android.ugc.aweme.commerce.sdk.collection.MobUtils"
            java.lang.String r13 = "mobDeleteCollectionBoardShow"
            java.lang.String r14 = "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;)V"
            java.lang.String r15 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r9, r10, r11, r12, r13, r14, r15)
            return
        La2:
            java.lang.String r1 = "group_buy"
            goto L7f
        La5:
            java.lang.String r1 = "product"
            goto L7f
        La8:
            r8 = r6
            r2 = r6
            r7 = r6
            r5 = r6
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.collection.CancelCollectFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d070e, viewGroup, false);
    }
}
