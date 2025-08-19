package kotlin.jvm.internal;

import X.C0X9C;
import X.C0XTA;
import X.C0XUH;
import X.C1160410gC4;
import X.C19818112Zc;
import X.C842210Wu8;
import X.C857410XdY;
import X.C857420XdZ;
import X.InterfaceC852270XOs;
import android.app.Activity;
import android.app.PendingIntent;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.location.Criteria;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.initiative.InitiativeLoadMorePresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.AbsLessonListPresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.FilterCategory;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.route.LynxPageLaunchModeInterceptor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.feedback.AdHintPersonalRecommendService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolderLight;
import com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew;
import com.ss.android.ugc.aweme.feed.danmaku.widget.DanAuthorEditText;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DPPPauseModeWordsLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.hamlet.impl.debugBall.DebugPanelManager;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDK;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDKV2;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.ui.UserActionConsumer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class ALambdaS294S0300000_20 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS294S0300000_20(Activity activity, Intent intent, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l2 = activity;
        this.l0 = intent;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS294S0300000_20(Activity activity, LynxPageLaunchModeInterceptor lynxPageLaunchModeInterceptor, LinkedList linkedList, int i) {
        super(0);
        this.$t = i;
        this.l1 = activity;
        this.l2 = lynxPageLaunchModeInterceptor;
        this.l0 = linkedList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS294S0300000_20(Context context, Intent intent, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l2 = context;
        this.l0 = intent;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS294S0300000_20(LocationManager locationManager, Criteria criteria, PendingIntent pendingIntent, int i) {
        super(0);
        this.$t = i;
        this.l2 = locationManager;
        this.l0 = criteria;
        this.l1 = pendingIntent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS294S0300000_20(LessonCategoryState lessonCategoryState, OrientationType orientationType, LessonListSourceType lessonListSourceType, int i) {
        super(0);
        this.$t = i;
        this.l0 = lessonCategoryState;
        this.l1 = orientationType;
        this.l2 = lessonListSourceType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS294S0300000_20(DanmakuListItemViewHolderLight danmakuListItemViewHolderLight, View view, DanmakuStruct danmakuStruct, int i) {
        super(0);
        this.$t = i;
        this.l2 = danmakuListItemViewHolderLight;
        this.l0 = view;
        this.l1 = danmakuStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS294S0300000_20(DPPPauseModeWordsLayout dPPPauseModeWordsLayout, DPPPauseModeWordsLayout dPPPauseModeWordsLayout2, ArrayList<C857420XdZ> arrayList, VideoItemParams videoItemParams) {
        super(0);
        this.$t = videoItemParams;
        this.l2 = dPPPauseModeWordsLayout;
        this.l0 = dPPPauseModeWordsLayout2;
        this.l1 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS294S0300000_20(DebugPanelManager debugPanelManager, FragmentActivity fragmentActivity, View view, int i) {
        super(0);
        this.$t = i;
        this.l2 = debugPanelManager;
        this.l0 = fragmentActivity;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS294S0300000_20(Function0 function0, Class cls, AbsLessonListPresenter absLessonListPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = function0;
        this.l1 = cls;
        this.l2 = absLessonListPresenter;
    }

    /* renamed from: com_bytedance_bpea_entry_api_device_info_BluetoothEntry$Companion$startLeScanUnsafe$2_-641115662_android_bluetooth_BluetoothAdapter_startLeScan$0, reason: not valid java name */
    public static boolean m3127x85dcd2d5(BluetoothAdapter bluetoothAdapter, UUID[] uuidArr, BluetoothAdapter.LeScanCallback leScanCallback) {
        if (HeliosOptimize.shouldSkip(100024, bluetoothAdapter)) {
            return bluetoothAdapter.startLeScan(uuidArr, leScanCallback);
        }
        Object[] objArr = {uuidArr, leScanCallback};
        if (HeliosOptimize.shouldSkip(100024, bluetoothAdapter, objArr)) {
            return bluetoothAdapter.startLeScan(uuidArr, leScanCallback);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "([Ljava/util/UUID;Landroid/bluetooth/BluetoothAdapter$LeScanCallback;)Z");
        extraInfo.setHashTokenValue(-641115662);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100024, "android/bluetooth/BluetoothAdapter", "startLeScan", bluetoothAdapter, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : bluetoothAdapter.startLeScan(uuidArr, leScanCallback);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS294S0300000_20 aLambdaS294S0300000_20) {
        LottieComposition lottieComposition = (LottieComposition) aLambdaS294S0300000_20.l1;
        if (lottieComposition != null) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) aLambdaS294S0300000_20.l2;
            lottieAnimationView.disableRecycleBitmap();
            lottieAnimationView.setComposition(lottieComposition);
        }
        Function1 function1 = (Function1) aLambdaS294S0300000_20.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS294S0300000_20 aLambdaS294S0300000_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) aLambdaS294S0300000_20.l2, (Intent) aLambdaS294S0300000_20.l0, (Bundle) aLambdaS294S0300000_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS294S0300000_20 aLambdaS294S0300000_20) {
        ((DebugPanelManager) aLambdaS294S0300000_20.l2).LJIILJJIL((FragmentActivity) aLambdaS294S0300000_20.l0, (View) aLambdaS294S0300000_20.l1, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS294S0300000_20 aLambdaS294S0300000_20) {
        UserActionConsumer userActionConsumer = DialogMonitorSDK.LIZIZ;
        if (userActionConsumer != null) {
            userActionConsumer.onKeyEvent((Window) aLambdaS294S0300000_20.l2, (View) aLambdaS294S0300000_20.l1, (KeyEvent) aLambdaS294S0300000_20.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS294S0300000_20 aLambdaS294S0300000_20) {
        UserActionConsumer userActionConsumer = DialogMonitorSDKV2.LIZIZ;
        if (userActionConsumer != null) {
            userActionConsumer.onKeyEvent((Window) aLambdaS294S0300000_20.l2, (View) aLambdaS294S0300000_20.l1, (KeyEvent) aLambdaS294S0300000_20.l0);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$17(ALambdaS294S0300000_20 aLambdaS294S0300000_20) {
        return new C0XUH(((C0XTA) aLambdaS294S0300000_20.l1).LJI, (Bitmap) aLambdaS294S0300000_20.l0, (InterfaceC852270XOs) aLambdaS294S0300000_20.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS294S0300000_20 aLambdaS294S0300000_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Context) aLambdaS294S0300000_20.l2, (Intent) aLambdaS294S0300000_20.l0, (Bundle) aLambdaS294S0300000_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS294S0300000_20 aLambdaS294S0300000_20) {
        return Boolean.valueOf(m3127x85dcd2d5((BluetoothAdapter) aLambdaS294S0300000_20.l2, (UUID[]) aLambdaS294S0300000_20.l1, (BluetoothAdapter.LeScanCallback) aLambdaS294S0300000_20.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS294S0300000_20 aLambdaS294S0300000_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_requestSingleUpdate((LocationManager) aLambdaS294S0300000_20.l2, (Criteria) aLambdaS294S0300000_20.l0, (PendingIntent) aLambdaS294S0300000_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS294S0300000_20 aLambdaS294S0300000_20) {
        final View view = (View) aLambdaS294S0300000_20.l1;
        final Fragment fragment = (Fragment) aLambdaS294S0300000_20.l0;
        final C842210Wu8 c842210Wu8 = (C842210Wu8) aLambdaS294S0300000_20.l2;
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0WuB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Fragment fragment2 = fragment;
                if (fragment2 != null && fragment2.isAdded() && !fragment.isDetached() && !fragment.isRemoving() && fragment.getActivity() != null) {
                    DuxPopover duxPopover = c842210Wu8.f2403m;
                    if (duxPopover != null) {
                        duxPopover.show(view, 3, true);
                    }
                    c842210Wu8.n0().ql1(false);
                }
            }
        }, 500L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS294S0300000_20 aLambdaS294S0300000_20) {
        return new LessonOperationState(null, null, null, new FilterCategory((LessonCategoryState) aLambdaS294S0300000_20.l0, (OrientationType) aLambdaS294S0300000_20.l1, (LessonListSourceType) aLambdaS294S0300000_20.l2, System.currentTimeMillis()), null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS294S0300000_20 aLambdaS294S0300000_20) {
        C857410XdY c857410XdY = ((DPPPauseModeWordsLayout) aLambdaS294S0300000_20.l2).b;
        ArrayList list = (ArrayList) aLambdaS294S0300000_20.l0;
        VideoItemParams videoItemParams = (VideoItemParams) aLambdaS294S0300000_20.l1;
        c857410XdY.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        c857410XdY.e = videoItemParams;
        c857410XdY.d.clear();
        c857410XdY.d.addAll(list);
        c857410XdY.g = true;
        c857410XdY.notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS294S0300000_20 aLambdaS294S0300000_20) {
        return ((String) ((InitiativeLoadMorePresenter) aLambdaS294S0300000_20.l2).p.getValue()) + '_' + ((String) ((Function0) aLambdaS294S0300000_20.l0).invoke()) + '_' + ((Class) aLambdaS294S0300000_20.l1).getCanonicalName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS294S0300000_20 aLambdaS294S0300000_20) {
        return ((String) ((AbsLessonListPresenter) aLambdaS294S0300000_20.l2).r.getValue()) + '_' + ((String) ((Function0) aLambdaS294S0300000_20.l0).invoke()) + '_' + ((Class) aLambdaS294S0300000_20.l1).getCanonicalName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS294S0300000_20 aLambdaS294S0300000_20) {
        if (((LynxPageLaunchModeInterceptor) aLambdaS294S0300000_20.l2).isActive((Activity) aLambdaS294S0300000_20.l1)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("do real close ");
            sb.append((Activity) aLambdaS294S0300000_20.l1);
            C1160410gC4.LIZJ("LynxPageLaunchMode", StringBuilderCache.release(sb));
            ((Activity) aLambdaS294S0300000_20.l1).finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS294S0300000_20 aLambdaS294S0300000_20) throws Resources.NotFoundException {
        String string;
        String str;
        if (AdHintPersonalRecommendService.LIZIZ) {
            string = ((Context) aLambdaS294S0300000_20.l1).getResources().getString(R.string.__res_0x7f110296);
        } else {
            string = null;
        }
        if (AdHintPersonalRecommendService.LIZIZ) {
            str = "confirm";
        } else {
            str = "close";
        }
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("feed_ad", AwemeRawAdExtensions.LIZIZ((Aweme) aLambdaS294S0300000_20.l0), "ad_guide_panel", null);
        c19818112ZcLJ.LIZJ(str, "click_popup_option");
        c19818112ZcLJ.LIZLLL("video_dislike_button", "refer");
        c19818112ZcLJ.LJIIIZ();
        ((Function1) aLambdaS294S0300000_20.l2).invoke(string);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$11(kotlin.jvm.internal.ALambdaS294S0300000_20 r14) {
        /*
            java.lang.Object r0 = r14.l2
            com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolderLight r0 = (com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolderLight) r0
            android.app.Activity r11 = r0.getActivity()
            boolean r0 = r11 instanceof androidx.fragment.app.FragmentActivity
            r8 = 0
            if (r0 == 0) goto Lb8
            androidx.fragment.app.FragmentActivity r11 = (androidx.fragment.app.FragmentActivity) r11
            if (r11 == 0) goto Lb8
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r11)
            android.widget.FrameLayout r2 = new android.widget.FrameLayout
            r2.<init>(r11)
            r1 = 2131562818(0x7f0d1142, float:1.8751076E38)
            android.view.View r5 = r3.inflate(r1, r2)
            if (r5 == 0) goto Lb8
            java.lang.Object r2 = r14.l0
            android.view.View r2 = (android.view.View) r2
            java.lang.Object r12 = r14.l1
            com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct r12 = (com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct) r12
            java.lang.Object r10 = r14.l2
            com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolderLight r10 = (com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolderLight) r10
            com.bytedance.dux.popover.DuxPopover$Builder r1 = new com.bytedance.dux.popover.DuxPopover$Builder
            r1.<init>(r11)
            r4 = 0
            r1.setUseDefaultView(r4)
            r1.setView(r5)
            r3 = 1
            r1.setNeedArrow(r3)
            com.bytedance.dux.popover.DuxPopover r13 = r1.build()
            r1 = 2131372205(0x7f0a28ad, float:1.8364466E38)
            android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r1)
            r7 = 8
            if (r6 == 0) goto Lc2
            java.lang.String r1 = r12.getUserId()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 != 0) goto Lbf
            r6.setVisibility(r4)
            Y.ACListenerS13S0400000_20 r9 = new Y.ACListenerS13S0400000_20
            r14 = 1
            r9.<init>(r10, r11, r12, r13, r14)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r6, r9)
            r6 = 1
        L6d:
            r1 = 2131372203(0x7f0a28ab, float:1.8364462E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r1)
            if (r1 == 0) goto La2
            if (r0 == 0) goto Lbb
            java.lang.String r9 = r12.getUserId()
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            if (r9 != 0) goto L94
            X.0X32 r9 = r10.m2()
            com.ss.android.ugc.aweme.feed.model.Aweme r9 = r9.i
            if (r9 == 0) goto L8e
            java.lang.String r8 = r9.getAuthorUid()
        L8e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 == 0) goto Lbb
        L94:
            r1.setVisibility(r4)
            Y.ACListenerS13S0400000_20 r9 = new Y.ACListenerS13S0400000_20
            r14 = 2
            r9.<init>(r10, r11, r12, r13, r14)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r9)
            int r6 = r6 + 1
        La2:
            r0 = 2131372244(0x7f0a28d4, float:1.8364546E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            if (r1 == 0) goto Lb3
            r0 = 2
            if (r6 == r0) goto Lb0
            r4 = 8
        Lb0:
            r1.setVisibility(r4)
        Lb3:
            r0 = 80
            r13.show(r2, r0, r3)
        Lb8:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lbb:
            r1.setVisibility(r7)
            goto La2
        Lbf:
            r6.setVisibility(r7)
        Lc2:
            r6 = 0
            goto L6d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS294S0300000_20.invoke$11(kotlin.jvm.internal.ALambdaS294S0300000_20):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$12(kotlin.jvm.internal.ALambdaS294S0300000_20 r5) {
        /*
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew r0 = (com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew) r0
            io.reactivex.subjects.BehaviorSubject<java.lang.Boolean> r2 = r0.subject
            r4 = 0
            if (r2 == 0) goto L21
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.feed.danmaku.widget.DanAuthorEditText r0 = (com.ss.android.ugc.aweme.feed.danmaku.widget.DanAuthorEditText) r0
            android.text.Editable r0 = r0.getText()
            if (r0 == 0) goto Ld4
            int r1 = r0.length()
            r0 = 1
            if (r1 <= 0) goto Ld4
        L1a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r2.onNext(r0)
        L21:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.feed.danmaku.widget.DanAuthorEditText r0 = (com.ss.android.ugc.aweme.feed.danmaku.widget.DanAuthorEditText) r0
            android.text.Editable r0 = r0.getText()
            if (r0 == 0) goto Ld1
            int r1 = r0.length()
        L2f:
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew r0 = (com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew) r0
            int r3 = r0.getTextMaxLength()
            int r3 = r3 - r1
            r2 = 2131372226(0x7f0a28c2, float:1.836451E38)
            r1 = 2131372272(0x7f0a28f0, float:1.8364602E38)
            if (r3 >= 0) goto La2
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew r0 = (com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew) r0
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.getQuery()
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r0.find(r1)
            if (r1 == 0) goto L5a
            r1.visible()
            java.lang.String r0 = java.lang.String.valueOf(r3)
            r1.text(r0)
        L5a:
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew r0 = (com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew) r0
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.getQuery()
            if (r0 == 0) goto L84
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.find(r2)
            if (r0 == 0) goto L84
            android.view.View r2 = r0.viewNullable()
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r2 == 0) goto L84
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.feed.danmaku.widget.DanAuthorEditText r0 = (com.ss.android.ugc.aweme.feed.danmaku.widget.DanAuthorEditText) r0
            android.content.Context r1 = r0.getContext()
            r0 = 1113587712(0x42600000, float:56.0)
            float r0 = com.bytedance.common.utility.UIUtils.sp2px(r1, r0)
            int r0 = (int) r0
            r2.setMinHeight(r0)
        L84:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.feed.danmaku.widget.DanAuthorEditText r0 = (com.ss.android.ugc.aweme.feed.danmaku.widget.DanAuthorEditText) r0
            android.text.Editable r0 = r0.getText()
            if (r0 == 0) goto L9f
            java.lang.String r1 = r0.toString()
            if (r1 == 0) goto L9f
            java.lang.Object r0 = r5.l0
            X.0X9C r0 = (X.C0X9C) r0
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r0 = r0.LJIILIIL
            if (r0 == 0) goto L9f
            r0.invoke(r1)
        L9f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La2:
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew r0 = (com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew) r0
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.getQuery()
            if (r0 == 0) goto Lb5
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.find(r1)
            if (r0 == 0) goto Lb5
            r0.gone()
        Lb5:
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew r0 = (com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew) r0
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.getQuery()
            if (r0 == 0) goto L84
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.find(r2)
            if (r0 == 0) goto L84
            android.view.View r0 = r0.viewNullable()
            android.widget.TextView r0 = (android.widget.TextView) r0
            if (r0 == 0) goto L84
            r0.setMinHeight(r4)
            goto L84
        Ld1:
            r1 = 0
            goto L2f
        Ld4:
            r0 = 0
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS294S0300000_20.invoke$12(kotlin.jvm.internal.ALambdaS294S0300000_20):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS294S0300000_20(Window window, View view, KeyEvent keyEvent, int i) {
        super(0);
        this.$t = i;
        this.l2 = window;
        this.l1 = view;
        this.l0 = keyEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS294S0300000_20(BluetoothAdapter bluetoothAdapter, UUID[] uuidArr, BluetoothAdapter.LeScanCallback leScanCallback, int i) {
        super(0);
        this.$t = i;
        this.l2 = bluetoothAdapter;
        this.l1 = uuidArr;
        this.l0 = leScanCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS294S0300000_20(DanmakuInputFragmentNew danmakuInputFragmentNew, DanAuthorEditText danAuthorEditText, C0X9C c0x9c, int i) {
        super(0);
        this.$t = i;
        this.l2 = danmakuInputFragmentNew;
        this.l1 = danAuthorEditText;
        this.l0 = c0x9c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS294S0300000_20(Context context, Context context2, Aweme aweme, Function1<? super String, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = context;
        this.l0 = context2;
        this.l2 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS294S0300000_20(LottieComposition lottieComposition, LottieComposition lottieComposition2, Function1<? super Boolean, Unit> function1, LottieAnimationView lottieAnimationView) {
        super(0);
        this.$t = lottieAnimationView;
        this.l1 = lottieComposition;
        this.l0 = lottieComposition2;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS294S0300000_20(C0XTA c0xta, Bitmap bitmap, InterfaceC852270XOs interfaceC852270XOs, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0xta;
        this.l0 = bitmap;
        this.l2 = interfaceC852270XOs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS294S0300000_20(View view, Fragment fragment, C842210Wu8 c842210Wu8, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l0 = fragment;
        this.l2 = c842210Wu8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS294S0300000_20(Function0 function0, Class cls, InitiativeLoadMorePresenter initiativeLoadMorePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = function0;
        this.l1 = cls;
        this.l2 = initiativeLoadMorePresenter;
    }
}
