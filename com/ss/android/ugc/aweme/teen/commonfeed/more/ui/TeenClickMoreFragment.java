package com.ss.android.ugc.aweme.teen.commonfeed.more.ui;

import X.C1295300jhd;
import X.C1298460jmj;
import X.C1304100jvp;
import X.C1308640k39;
import X.C1308770k3M;
import X.C1308860k3V;
import X.C1308930k3c;
import X.C1309020k3l;
import X.C1309700k4r;
import X.C1309730k4u;
import X.C1309740k4v;
import X.C1311300k7R;
import X.C1311360k7X;
import X.C1311970k8W;
import X.C21629519e6;
import X.C2271808oT;
import X.C2273108og;
import X.C2337808z7;
import X.C23598096j;
import X.C817760Vvn;
import X.InterfaceC1309670k4o;
import X.InterfaceC1312240k8x;
import X.InterfaceC20710615uH;
import X.InterfaceC568220MAf;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS65S0100000_28;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Bundle;
import android.util.Property;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.SafeBottomDialogFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.abtest.TeenEnableAutoPlayExperiment;
import com.ss.android.ugc.aweme.teen.commonfeed.abtest.TeenNewLongPressPanelStyleExperiment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedInteraction;
import com.ss.android.ugc.aweme.teen.commonfeed.more.TeenMoreBehaviorFactory;
import com.ss.android.ugc.aweme.teen.commonfeed.more.TeenMoreBehaviorFactoryV2;
import com.ss.android.ugc.aweme.teen.commonfeed.more.share.ShareServiceWrapper;
import com.ss.android.ugc.aweme.teen.commonfeed.more.share.TeenShareDownloadLayout;
import com.ss.android.ugc.aweme.teen.commonfeed.utils.ShareMobHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class TeenClickMoreFragment extends SafeBottomDialogFragment implements InterfaceC20710615uH, InterfaceC568220MAf {
    public static final C1309740k4v Companion = new Object() { // from class: X.0k4v
    };
    public static final Map<String, Integer> behaviorPriority = MapsKt__MapsKt.mapOf(TuplesKt.to("download", 0), TuplesKt.to("speed_play", 100), TuplesKt.to("auto_play", Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT)), TuplesKt.to("copy", 300), TuplesKt.to("dislike", 400), TuplesKt.to("report", Integer.valueOf(LivePhotoEditExperiments.DEFAULT)), TuplesKt.to("block", 600));
    public InterfaceC1309670k4o blockListener;
    public boolean canMobCancel;
    public View contentView;
    public Fragment fromFragment;
    public boolean layoutCenter;
    public boolean needCheckCancel;
    public ShareMobHelper shareMobHelper;
    public boolean showNextDownloadStep;
    public QUIManager uiManager;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final C1309020k3l data = new C1309020k3l();
    public long startTime = System.currentTimeMillis();
    public final Lazy verticalActionViewHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 738));

    private final void dismissMemoryLeakWorkaround() {
        this.uiManager = null;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.SafeBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/commonfeed/more/ui/TeenClickMoreFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.SafeBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TeenClickMoreFragment";
    }

    public void onDownloadCancel() {
    }

    public void onStoragePermissionNegative() {
    }

    public final InterfaceC1309670k4o getBlockListener() {
        return this.blockListener;
    }

    public final C1309020k3l getData() {
        return this.data;
    }

    public final Fragment getFromFragment() {
        return this.fromFragment;
    }

    public final boolean getLayoutCenter() {
        return this.layoutCenter;
    }

    public final ShareMobHelper getMobShareHelper() {
        return this.shareMobHelper;
    }

    public void onPanelDismiss() {
        dismiss();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.SafeBottomDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        dismissMemoryLeakWorkaround();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        super.dismissAllowingStateLoss();
        dismissMemoryLeakWorkaround();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        dismissMemoryLeakWorkaround();
    }

    private final TeenMoreVerticalActionViewHelper getVerticalActionViewHelper() {
        return (TeenMoreVerticalActionViewHelper) this.verticalActionViewHelper$delegate.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C1311970k8W c1311970k8W = C1311970k8W.a;
        C1311970k8W.LJI("share_panel_show");
        _$_clearFindViewByIdCache();
    }

    private final void initData() {
        ShareServiceWrapper shareServiceWrapper;
        C1309020k3l c1309020k3l = this.data;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            shareServiceWrapper = new ShareServiceWrapper(activity, this);
        } else {
            shareServiceWrapper = null;
        }
        c1309020k3l.LJI = shareServiceWrapper;
    }

    @Override // X.InterfaceC20710615uH
    public void onDownloadStart() {
        TeenShareDownloadLayout teenShareDownloadLayout = (TeenShareDownloadLayout) _$_findCachedViewById(R.id.z7k);
        if (teenShareDownloadLayout != null) {
            teenShareDownloadLayout.LIZJ("downloading");
        }
        this.startTime = System.currentTimeMillis();
        this.canMobCancel = true;
    }

    private final void checkSystemAlbumActivityState() {
        TeenShareDownloadLayout teenShareDownloadLayout;
        PackageManager packageManager;
        try {
            Intent intentMakeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_GALLERY");
            intentMakeMainSelectorActivity.addFlags(268435456);
            Context context = getContext();
            if ((context == null || (packageManager = context.getPackageManager()) == null || intentMakeMainSelectorActivity.resolveActivity(packageManager) == null) && (teenShareDownloadLayout = (TeenShareDownloadLayout) _$_findCachedViewById(R.id.z7k)) != null) {
                teenShareDownloadLayout.h = false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.mor.ui.tee26", "chsysalbacsta1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void ensureCancelDownload() {
        ShareServiceWrapper shareServiceWrapper;
        InterfaceC1312240k8x interfaceC1312240k8x;
        C1309020k3l c1309020k3l = this.data;
        Aweme aweme = c1309020k3l.LIZIZ;
        if (aweme != null && (shareServiceWrapper = c1309020k3l.LJI) != null && (interfaceC1312240k8x = shareServiceWrapper.LIZIZ) != null) {
            interfaceC1312240k8x.LIZJ(R.string.__res_0x7f118862, aweme);
        }
        if (this.canMobCancel) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.startTime;
            ShareMobHelper shareMobHelper = this.shareMobHelper;
            if (shareMobHelper != null) {
                shareMobHelper.LIZIZ("cancel", String.valueOf(jCurrentTimeMillis));
            }
        }
        this.needCheckCancel = true;
    }

    private final String getMobDownloadStatus() {
        VideoControl videoControl;
        if (C1308640k39.LIZ() && _$_findCachedViewById(R.id.z7k).getVisibility() != 8) {
            Aweme aweme = this.data.LIZIZ;
            if (aweme != null && (videoControl = aweme.getVideoControl()) != null && Intrinsics.areEqual(videoControl.allowDownload, Boolean.TRUE)) {
                return "download_available";
            }
            return "download_unavailable";
        }
        return "no_download_button";
    }

    public final void jumpToAlbum() {
        PackageManager packageManager;
        Intent intentMakeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_GALLERY");
        intentMakeMainSelectorActivity.addFlags(268435456);
        Context context = getContext();
        if (context != null && (packageManager = context.getPackageManager()) != null && intentMakeMainSelectorActivity.resolveActivity(packageManager) != null) {
            try {
                Context context2 = getContext();
                if (context2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intentMakeMainSelectorActivity);
                }
                dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.mor.ui.tee26", "jutalb", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    private final void tryPlayGuideAnim() {
        TeenShareDownloadLayout teenShareDownloadLayout = (TeenShareDownloadLayout) _$_findCachedViewById(R.id.z7k);
        if (teenShareDownloadLayout != null && teenShareDownloadLayout.getVisibility() == 0 && Intrinsics.areEqual(teenShareDownloadLayout.getCurState(), "available") && Keva.getRepo("teen_share_btn_guide_repo").getBoolean("teen_share_btn_guide_key", true)) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.03f, 1.0f, 1.03f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(700L);
            scaleAnimation.setRepeatMode(2);
            scaleAnimation.setRepeatCount(5);
            teenShareDownloadLayout.setAnimation(scaleAnimation);
            teenShareDownloadLayout.startAnimation(teenShareDownloadLayout.getAnimation());
            Keva.getRepo("teen_share_btn_guide_repo").storeBoolean("teen_share_btn_guide_key", false);
        }
    }

    @Override // X.InterfaceC20702915t2
    public void onDownloadFailure() {
        int i;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.startTime;
        TeenShareDownloadLayout teenShareDownloadLayout = (TeenShareDownloadLayout) _$_findCachedViewById(R.id.z7k);
        if (teenShareDownloadLayout != null) {
            teenShareDownloadLayout.LIZJ("fail");
        }
        ShareMobHelper shareMobHelper = this.shareMobHelper;
        if (shareMobHelper != null) {
            shareMobHelper.LIZIZ("failed", String.valueOf(jCurrentTimeMillis));
        }
        this.canMobCancel = false;
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            i = 1;
        } else {
            i = 2;
        }
        ShareServiceWrapper shareServiceWrapper = this.data.LJI;
        if (shareServiceWrapper == null || (str = shareServiceWrapper.LIZJ) == null) {
            str = "";
        }
        C1311300k7R.LIZ(Integer.valueOf(i), str, "");
    }

    private final void initDownLoadBtn() {
        boolean z;
        String str;
        String str2;
        View view_$_findCachedViewById;
        ViewGroup.MarginLayoutParams marginLayoutParamsLJIIJJI;
        VideoControl videoControl;
        ArrayList<String> arrayList = this.data.LIZ;
        if (arrayList != null && !arrayList.contains("download")) {
            z = true;
        } else {
            z = false;
        }
        if (!z && C1308640k39.LIZ()) {
            ArrayList<String> arrayList2 = this.data.LIZ;
            if (arrayList2 != null) {
                arrayList2.remove("download");
            }
            if (C21629519e6.LJJJIL(this.data.LIZIZ)) {
                str = "type_photo";
            } else {
                str = "type_video";
            }
            Aweme aweme = this.data.LIZIZ;
            if (aweme != null && (videoControl = aweme.getVideoControl()) != null && Intrinsics.areEqual(videoControl.allowDownload, Boolean.TRUE)) {
                str2 = "available";
            } else {
                str2 = "invalid";
            }
            if (((Boolean) TeenNewLongPressPanelStyleExperiment.LIZ.getValue()).booleanValue() && (view_$_findCachedViewById = _$_findCachedViewById(R.id.z7k)) != null && (marginLayoutParamsLJIIJJI = UiExtKt.LJIIJJI(view_$_findCachedViewById)) != null) {
                float f = 16;
                marginLayoutParamsLJIIJJI.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParamsLJIIJJI.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            TeenShareDownloadLayout teenShareDownloadLayout = (TeenShareDownloadLayout) _$_findCachedViewById(R.id.z7k);
            if (teenShareDownloadLayout != null && (!Intrinsics.areEqual(teenShareDownloadLayout.f, str) || !Intrinsics.areEqual(teenShareDownloadLayout.e, str2))) {
                teenShareDownloadLayout.f = str;
                teenShareDownloadLayout.e = str2;
                teenShareDownloadLayout.LIZIZ();
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.z7k);
            if (view_$_findCachedViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS65S0100000_28(this, 81));
                return;
            }
            return;
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.z7k);
        if (view_$_findCachedViewById3 == null) {
            return;
        }
        view_$_findCachedViewById3.setVisibility(8);
    }

    private final void mobShowAutoPlay() {
        String authorUid;
        String str;
        String str2;
        String aid;
        boolean zLIZ = ((C1308930k3c) TeenEnableAutoPlayExperiment.LIZIZ.getValue()).LIZ();
        Boolean value = C1308860k3V.LIZ.getValue();
        if (value != null) {
            zLIZ = value.booleanValue();
        }
        boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
        C1309020k3l c1309020k3l = this.data;
        Aweme aweme = c1309020k3l.LIZIZ;
        String enterFrom = c1309020k3l.LIZLLL;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        String str3 = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilder.appendParam("author_id", authorUid);
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str3 = aid;
        }
        eventMapBuilder.appendParam("group_id", str3);
        eventMapBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilder.appendParam("enter_method", "long_press");
        eventMapBuilder.appendParam("panel_type", "long_press");
        if (zLIZ) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilder.appendParam("show_type", str);
        if (zIsTeenModeON) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilder.appendParam("is_teen_mode", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("auto_play_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.teen.commonfeed.auto.play.TeenAutoPlayMobHelper", "com.ss.android.ugc.aweme.teen.commonfeed.auto.play.TeenAutoPlayMobHelper", "mobShowAutoPlay$teen_common_feed_release", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [androidx.fragment.app.Fragment, com.ss.android.ugc.aweme.teen.commonfeed.more.ui.TeenClickMoreFragment] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList] */
    private final void initBtnViews() throws Throwable {
        ?? arrayList;
        View view;
        ViewGroup viewGroup;
        int iDp2px;
        initDownLoadBtn();
        Context context = getContext();
        if (context != null) {
            ViewGroup viewGroup2 = null;
            boolean z = false;
            if (((Boolean) TeenNewLongPressPanelStyleExperiment.LIZ.getValue()).booleanValue()) {
                List<C1309730k4u> listLIZ = new TeenMoreBehaviorFactoryV2(this, this.data).LIZ();
                if (listLIZ != null && (view = this.contentView) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z7i)) != null) {
                    TeenMoreVerticalActionViewHelper verticalActionViewHelper = getVerticalActionViewHelper();
                    View view2 = this.contentView;
                    verticalActionViewHelper.getClass();
                    ViewGroup.MarginLayoutParams marginLayoutParamsLJIIJJI = UiExtKt.LJIIJJI(viewGroup);
                    if (marginLayoutParamsLJIIJJI != null) {
                        if (viewGroup.getVisibility() == 0) {
                            iDp2px = UnitUtils.dp2px(12.0d);
                        } else {
                            iDp2px = UnitUtils.dp2px(18.0d);
                        }
                        marginLayoutParamsLJIIJJI.topMargin = iDp2px;
                    }
                    ?? arrayList2 = new ArrayList();
                    ArrayList arrayList3 = (ArrayList) listLIZ;
                    Iterator it = arrayList3.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        final C1309730k4u c1309730k4u = (C1309730k4u) next;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(verticalActionViewHelper.LIZ), R.layout.__res_0x7f0d3663, viewGroup2, z);
                        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z8z);
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z81);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(R.id.z7g, c1309730k4u.LIZLLL);
                        appCompatImageView.setImageResource(c1309730k4u.LIZJ);
                        textView.setText(c1309730k4u.LIZ);
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C817760Vvn.LJ(), c1309730k4u.LIZIZ));
                        String str = c1309730k4u.LIZLLL;
                        if (Intrinsics.areEqual(str, "speed_play")) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z82);
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                            C2271808oT c2271808oT = (C2271808oT) verticalActionViewHelper.LIZJ.getValue();
                            if (c2271808oT != null) {
                                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                c2271808oT.a.setValue(new TeenFeedInteraction.InitSpeedPlaySelectorView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById));
                            }
                        } else if (Intrinsics.areEqual(str, "auto_play")) {
                            DuxSwitch duxSwitch = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z80);
                            duxSwitch.setVisibility(0);
                            duxSwitch.setChecked(Intrinsics.areEqual(C1308860k3V.LIZ.getValue(), Boolean.TRUE));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(duxSwitch, new CompoundButton.OnCheckedChangeListener() { // from class: X.04uG
                                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                                public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                                    Function1<? super View, Unit> function1 = c1309730k4u.LJ;
                                    if (function1 != null) {
                                        Intrinsics.checkNotNull(compoundButton);
                                        function1.invoke(compoundButton);
                                    }
                                }
                            });
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS16S0200000_2(verticalActionViewHelper, c1309730k4u, 1112));
                        if (i == CollectionsKt__CollectionsKt.getLastIndex(listLIZ)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z8y).setVisibility(8);
                        }
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        arrayList2.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        i = i2;
                        viewGroup2 = null;
                        z = false;
                    }
                    Iterator it2 = arrayList3.iterator();
                    ?? r2 = z;
                    while (it2.hasNext()) {
                        it2.next();
                        int i3 = r2 + 1;
                        if (r2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        viewGroup.addView((View) arrayList2.get(r2), new LinearLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                        r2 = i3;
                    }
                    if (view2 != null) {
                        view2.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            }
            List<C1309730k4u> listLIZJ = new TeenMoreBehaviorFactory(this, this.data).LIZJ();
            if (listLIZJ == null) {
                return;
            }
            C1309700k4r c1309700k4r = new C1309700k4r(context);
            boolean z2 = this.layoutCenter;
            ArrayList arrayList4 = (ArrayList) listLIZJ;
            boolean z3 = true;
            if (arrayList4.size() == 1 && !z2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1309700k4r.LIZ), R.layout.__res_0x7f0d3662, null, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                C1309700k4r.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, (C1309730k4u) arrayList4.get(0), false);
                arrayList = CollectionsKt__CollectionsJVMKt.listOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            } else {
                arrayList = new ArrayList();
                if (arrayList4.size() <= 4 || C1295300jhd.LIZ()) {
                    z3 = false;
                }
                Iterator it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    C1309730k4u c1309730k4u2 = (C1309730k4u) it3.next();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1309700k4r.LIZ), R.layout.__res_0x7f0d3661, null, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                    C1309700k4r.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, c1309730k4u2, z3);
                    arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                }
            }
            loadBtn((ViewGroup) _$_findCachedViewById(R.id.z7h), listLIZJ, arrayList);
        }
    }

    public final void setBlockListener(InterfaceC1309670k4o interfaceC1309670k4o) {
        this.blockListener = interfaceC1309670k4o;
    }

    public final void setFromFragment(Fragment fragment) {
        this.fromFragment = fragment;
    }

    public final void setLayoutCenter(boolean z) {
        this.layoutCenter = z;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.SafeBottomDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View view;
        super.onActivityCreated(bundle);
        View view2 = getView();
        Object parent = null;
        if (view2 != null) {
            parent = view2.getParent();
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            view.setBackgroundColor(0);
        }
        if (this.data.LJIIIIZZ) {
            setDialogNoDim();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        C2337808z7.LIZ.add(0);
        C1309020k3l c1309020k3l = this.data;
        this.shareMobHelper = new ShareMobHelper(this, c1309020k3l.LIZIZ, c1309020k3l.LIZLLL, c1309020k3l.LJ, c1309020k3l.LJFF);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        C1311360k7X c1311360k7XLIZ;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ensureCancelDownload();
        C2337808z7.LIZ.remove(0);
        super.onDismiss(dialog);
        if (!this.showNextDownloadStep && C21629519e6.LJJJIL(this.data.LIZIZ) && (c1311360k7XLIZ = C1304100jvp.LIZ(this.fromFragment)) != null && (qLiveData = c1311360k7XLIZ.e) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.SafeBottomDialogFragment, androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        C1311360k7X c1311360k7XLIZ;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(manager, "manager");
        super.show(manager, str);
        this.showNextDownloadStep = false;
        if (C21629519e6.LJJJIL(this.data.LIZIZ) && (c1311360k7XLIZ = C1304100jvp.LIZ(this.fromFragment)) != null && (qLiveData = c1311360k7XLIZ.e) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC20702915t2
    public void onDownloadProgress(int i, long j) {
        C1309020k3l c1309020k3l;
        Aweme aweme;
        ShareServiceWrapper shareServiceWrapper;
        InterfaceC1312240k8x interfaceC1312240k8x;
        TeenShareDownloadLayout teenShareDownloadLayout = (TeenShareDownloadLayout) _$_findCachedViewById(R.id.z7k);
        if (teenShareDownloadLayout != null && j >= 0) {
            teenShareDownloadLayout.b.setProgress(i);
            if (!teenShareDownloadLayout.g) {
                teenShareDownloadLayout.c.setVisibility(4);
                teenShareDownloadLayout.c.setText(teenShareDownloadLayout.LIZ(100, j));
                teenShareDownloadLayout.c.measure(0, 0);
                teenShareDownloadLayout.c.getLayoutParams().width = teenShareDownloadLayout.c.getMeasuredWidth();
                teenShareDownloadLayout.c.setText(teenShareDownloadLayout.LIZ(i, j));
                teenShareDownloadLayout.c.setVisibility(0);
                teenShareDownloadLayout.c.requestLayout();
                teenShareDownloadLayout.g = true;
            }
            teenShareDownloadLayout.c.setText(teenShareDownloadLayout.LIZ(i, j));
        }
        this.canMobCancel = true;
        if (this.needCheckCancel && (aweme = (c1309020k3l = this.data).LIZIZ) != null && (shareServiceWrapper = c1309020k3l.LJI) != null && (interfaceC1312240k8x = shareServiceWrapper.LIZIZ) != null) {
            interfaceC1312240k8x.LIZJ(R.string.__res_0x7f118862, aweme);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initBtnViews();
        tryPlayGuideAnim();
        ShareMobHelper shareMobHelper = this.shareMobHelper;
        if (shareMobHelper != null) {
            String status = getMobDownloadStatus();
            Intrinsics.checkNotNullParameter(status, "status");
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            EventMapBuilder eventMapBuilderLIZ = shareMobHelper.LIZ();
            eventMapBuilderLIZ.appendParam("enter_method", shareMobHelper.LIZLLL);
            eventMapBuilderLIZ.appendParam("download_status", status);
            Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1298460jmj.onEvent("teen_video_more_panel_show", mapBuilder);
        }
        C1311970k8W c1311970k8W = C1311970k8W.a;
        C1311970k8W.LIZ("share_panel_show");
        QUIManager qUIManagerLIZ = C23598096j.LIZ(this, new TeenClickMoreModule());
        this.uiManager = qUIManagerLIZ;
        if (qUIManagerLIZ != null) {
            qUIManagerLIZ.bind(TeenClickMoreModule.class, new C2273108og(this.data));
        }
        if (TeenEnableAutoPlayExperiment.LIZJ && !C1295300jhd.LIZ()) {
            mobShowAutoPlay();
        }
    }

    private final LinearLayout.LayoutParams generateBtnParam(int i, int i2) {
        int iDp2px;
        int iDp2px2;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int iDp2px3 = UnitUtils.dp2px(12.0d);
        int iDp2px4 = UnitUtils.dp2px(8.0d);
        layoutParams.gravity = 48;
        if (C1308640k39.LIZ() && _$_findCachedViewById(R.id.z7k).getVisibility() == 0) {
            iDp2px = UnitUtils.dp2px(12.0d);
        } else {
            iDp2px = UnitUtils.dp2px(18.0d);
        }
        layoutParams.topMargin = iDp2px;
        if (i <= 4) {
            if (i == 1) {
                layoutParams.width = 0;
                if (this.layoutCenter) {
                    iDp2px2 = UnitUtils.dp2px(78.0d);
                } else {
                    iDp2px2 = UnitUtils.dp2px(64.0d);
                }
                layoutParams.height = iDp2px2;
                layoutParams.gravity = 17;
                layoutParams.weight = 1.0f;
                layoutParams.rightMargin = UnitUtils.dp2px(12.0d);
            } else {
                layoutParams.width = 0;
                layoutParams.height = UnitUtils.dp2px(78.0d);
                layoutParams.weight = 1.0f;
            }
        } else {
            layoutParams.width = 0;
            layoutParams.height = UnitUtils.dp2px(77.0d);
            layoutParams.weight = 1.0f;
        }
        if (i2 == 0) {
            layoutParams.leftMargin = iDp2px3;
            return layoutParams;
        }
        if (i2 == i - 1) {
            layoutParams.leftMargin = iDp2px4;
            layoutParams.rightMargin = iDp2px3;
            return layoutParams;
        }
        layoutParams.leftMargin = iDp2px4;
        return layoutParams;
    }

    @Override // X.InterfaceC20702915t2
    public void onDownloadSuccess(String str, Boolean bool) {
        String str2;
        AwemeStatistics statistics;
        AwemeStatistics statistics2;
        checkSystemAlbumActivityState();
        final TeenShareDownloadLayout teenShareDownloadLayout = (TeenShareDownloadLayout) _$_findCachedViewById(R.id.z7k);
        if (teenShareDownloadLayout != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(teenShareDownloadLayout.b.getCornerRadius());
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(teenShareDownloadLayout.getResources(), R.color.BGInputReverse));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(teenShareDownloadLayout.b.getCornerRadius());
            gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(teenShareDownloadLayout.getResources(), R.color.__res_0x7f060156));
            teenShareDownloadLayout.b.setBackgroundDrawable(new TransitionDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2}));
            if (teenShareDownloadLayout.h) {
                teenShareDownloadLayout.d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, teenShareDownloadLayout.getResources().getDrawable(R.drawable.__res_0x7f085dde), (Drawable) null);
                teenShareDownloadLayout.d.setText(teenShareDownloadLayout.getResources().getString(R.string.__res_0x7f1188b5));
            } else {
                teenShareDownloadLayout.d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                teenShareDownloadLayout.d.setText(teenShareDownloadLayout.getResources().getString(R.string.__res_0x7f1188b9));
            }
            teenShareDownloadLayout.d.setAlpha(0.0f);
            teenShareDownloadLayout.d.setVisibility(0);
            teenShareDownloadLayout.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(teenShareDownloadLayout.getResources(), R.color.ConstTextInverse));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(teenShareDownloadLayout, (Property<TeenShareDownloadLayout, Float>) View.SCALE_X, 1.0f, 1.04f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(teenShareDownloadLayout, (Property<TeenShareDownloadLayout, Float>) View.SCALE_Y, 1.0f, 1.04f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(teenShareDownloadLayout.d, (Property<DmtTextView, Float>) View.ALPHA, 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(teenShareDownloadLayout.c, (Property<DmtTextView, Float>) View.ALPHA, 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(teenShareDownloadLayout, (Property<TeenShareDownloadLayout, Float>) View.SCALE_X, 1.04f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(teenShareDownloadLayout, (Property<TeenShareDownloadLayout, Float>) View.SCALE_Y, 1.04f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(150L);
            animatorSet.setInterpolator(new AccelerateInterpolator());
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0k4s
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    Drawable background = teenShareDownloadLayout.b.getBackground();
                    Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.TransitionDrawable");
                    ((TransitionDrawable) background).startTransition(150);
                }
            });
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.setDuration(150L);
            animatorSet2.setInterpolator(new AccelerateInterpolator());
            animatorSet2.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6);
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0k4t
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    teenShareDownloadLayout.LIZJ("success");
                    teenShareDownloadLayout.LIZIZ();
                }
            });
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(animatorSet, animatorSet2);
            animatorSet3.start();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.startTime;
        ShareMobHelper shareMobHelper = this.shareMobHelper;
        if (shareMobHelper != null) {
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            Map<String, String> mapBuilder = shareMobHelper.LIZ().builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1298460jmj.onEvent("teen_to_sys_photo_button_show", mapBuilder);
        }
        ShareMobHelper shareMobHelper2 = this.shareMobHelper;
        if (shareMobHelper2 != null) {
            shareMobHelper2.LIZIZ("success", String.valueOf(jCurrentTimeMillis));
        }
        Aweme aweme = this.data.LIZIZ;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            Aweme aweme2 = this.data.LIZIZ;
            long shareCount = 1;
            if (aweme2 != null && (statistics2 = aweme2.getStatistics()) != null) {
                shareCount = 1 + statistics2.getShareCount();
            }
            statistics.setShareCount(shareCount);
        }
        EventBusWrapper.postSticky(new C1308770k3M(this.data.LIZIZ));
        this.canMobCancel = false;
        ShareServiceWrapper shareServiceWrapper = this.data.LJI;
        if (shareServiceWrapper == null || (str2 = shareServiceWrapper.LIZJ) == null) {
            str2 = "";
        }
        C1311300k7R.LIZIZ(str2);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3665, viewGroup, false);
        this.contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void loadBtn(ViewGroup viewGroup, List<C1309730k4u> list, List<? extends View> list2) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view = list2.get(i);
            C1309730k4u c1309730k4u = list.get(i);
            viewGroup.addView(view, generateBtnParam(size, i));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(this, c1309730k4u, 1111));
        }
        View view2 = this.contentView;
        if (view2 != null) {
            view2.requestLayout();
        }
    }
}
