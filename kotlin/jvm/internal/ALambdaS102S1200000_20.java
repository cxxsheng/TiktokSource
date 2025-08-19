package kotlin.jvm.internal;

import X.C0X2F;
import X.C0XJU;
import X.C1022180cb7;
import X.C10IO;
import X.C1243490iM4;
import X.C1BQX;
import X.C1D5G;
import X.C395330FVg;
import X.C849830XFi;
import X.C852830XQw;
import X.C854540XXl;
import X.InterfaceC1909320zfz;
import X.InterfaceC835660WjZ;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.novelapi.INovelService;
import com.bytedance.ies.ugc.aweme.novelapi.NovelServiceProxy;
import com.bytedance.locallife.poi.newdetail.component.feed.coi.CoiDoubleUICell;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsNitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.controller.MPFHomeControllerGuideComponent$controllerStateListener$1;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.notification.general.view.GeneralNotificationButtonView;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameUser;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.sidebar.SideBarNestedScrollView;
import com.ss.android.ugc.aweme.sidebar.combine.HomeSideBarLogicManager;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarDarkBgSetting;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarLoadOptV1AB;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class ALambdaS102S1200000_20 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S1200000_20(String str, Context context, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = context;
        this.l2 = bundle;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS102S1200000_20 aLambdaS102S1200000_20, Object obj) {
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap((Map) aLambdaS102S1200000_20.l1);
        mutableMap.putAll((Map) obj);
        C1243490iM4.LIZIZ().monitorThrowable((Throwable) aLambdaS102S1200000_20.l2, aLambdaS102S1200000_20.s0, mutableMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS102S1200000_20 aLambdaS102S1200000_20, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        ((GeneralNotificationButtonView) aLambdaS102S1200000_20.l2).LIZJ(2, (C0X2F) aLambdaS102S1200000_20.l1, aLambdaS102S1200000_20.s0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS102S1200000_20 aLambdaS102S1200000_20, Object obj) {
        Intent startActivity = (Intent) obj;
        Intrinsics.checkNotNullParameter(startActivity, "$this$startActivity");
        if (((Context) aLambdaS102S1200000_20.l1) instanceof Application) {
            startActivity.addFlags(268435456);
        }
        startActivity.putExtra("gameId", aLambdaS102S1200000_20.s0);
        GameOrientation gameOrientation = (GameOrientation) aLambdaS102S1200000_20.l2;
        if (gameOrientation != null) {
            startActivity.putExtra("orientation", gameOrientation.getType());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS102S1200000_20 aLambdaS102S1200000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            MPFHomeControllerGuideComponent$controllerStateListener$1 mPFHomeControllerGuideComponent$controllerStateListener$1 = (MPFHomeControllerGuideComponent$controllerStateListener$1) aLambdaS102S1200000_20.l2;
            String str = aLambdaS102S1200000_20.s0;
            Intrinsics.checkNotNull(str);
            C854540XXl c854540XXl = (C854540XXl) aLambdaS102S1200000_20.l1;
            Intrinsics.checkNotNull(c854540XXl);
            String strLIZIZ = c854540XXl.LIZIZ();
            mPFHomeControllerGuideComponent$controllerStateListener$1.getClass();
            C1022180cb7 c1022180cb7 = new C1022180cb7("homepage_home", strLIZIZ, 5);
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c1022180cb7.LIZIZ = str;
            C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
            if (mPFHomeTabBubbleAbility != null) {
                mPFHomeTabBubbleAbility.Cb0(c1022180cb7, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS102S1200000_20 aLambdaS102S1200000_20, Object obj) {
        INovelService it = (INovelService) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isInit()) {
            it.init(AppContextManager.INSTANCE.getApplicationContext());
        }
        INovelService iNovelServiceLIZ = NovelServiceProxy.LIZ();
        String str = aLambdaS102S1200000_20.s0;
        Context context = (Context) aLambdaS102S1200000_20.l1;
        Bundle bundle = (Bundle) aLambdaS102S1200000_20.l2;
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNull(uri);
            iNovelServiceLIZ.navigationTo(context, uri, bundle);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.nov1.rou.NovelRouter$open$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("NovelSDKNovelRouter", th.getMessage());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS102S1200000_20 aLambdaS102S1200000_20, Object obj) {
        int iIntValue;
        InterfaceC1909320zfz shapeDrawable = (InterfaceC1909320zfz) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        Context context = ((DuxTextView) aLambdaS102S1200000_20.l1).getContext();
        Integer cornerRadius = ((CoiDoubleUICell) aLambdaS102S1200000_20.l2).getCornerRadius();
        if (cornerRadius != null) {
            iIntValue = cornerRadius.intValue();
        } else {
            iIntValue = 2;
        }
        shapeDrawable.setCornerRadius(UIUtils.dip2Px(context, iIntValue));
        try {
            shapeDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(aLambdaS102S1200000_20.s0)});
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.new1.com3.f.coi2.PoiCoiDynamicView$bindData$textView$1$2$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS102S1200000_20 aLambdaS102S1200000_20, Object obj) {
        int iIntValue;
        InterfaceC835660WjZ shapeDrawable = (InterfaceC835660WjZ) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        Context context = ((DmtTextView) aLambdaS102S1200000_20.l1).getContext();
        Integer cornerRadius = ((com.ss.android.ugc.aweme.newdetail.component.feed.coi.CoiDoubleUICell) aLambdaS102S1200000_20.l2).getCornerRadius();
        if (cornerRadius != null) {
            iIntValue = cornerRadius.intValue();
        } else {
            iIntValue = 2;
        }
        shapeDrawable.setCornerRadius(UIUtils.dip2Px(context, iIntValue));
        try {
            shapeDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(aLambdaS102S1200000_20.s0)});
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.com3.f.coi2.PoiCoiDynamicView$bindData$textView$1$2$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS102S1200000_20 aLambdaS102S1200000_20, Object obj) {
        TextPaint paint;
        float lineWidth;
        TextView textView;
        String remarkName;
        boolean z;
        User user;
        String remarkName2;
        User user2;
        String nickname;
        boolean z2;
        String remarkName3;
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        PandaNickNameUser pandaNickNameUser = (PandaNickNameUser) aLambdaS102S1200000_20.l2;
        if (pandaNickNameUser.i) {
            pandaNickNameUser.i = false;
        } else if (RelationService.INSTANCE.remarkNameService().LIZ((User) aLambdaS102S1200000_20.l1)) {
            PandaNickNameUser pandaNickNameUser2 = (PandaNickNameUser) aLambdaS102S1200000_20.l2;
            String name = aLambdaS102S1200000_20.s0;
            String uid = ((User) aLambdaS102S1200000_20.l1).getUid();
            pandaNickNameUser2.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            int iLIZJ = (int) FunctoolsKt.LIZJ(25);
            FragmentActivity fragmentActivityLJJIJIIJI = pandaNickNameUser2.LJJIJIIJI();
            if (fragmentActivityLJJIJIIJI != null) {
                final View viewInflate = LayoutInflater.from(fragmentActivityLJJIJIIJI).inflate(R.layout.__res_0x7f0d2b99, (ViewGroup) null);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityLJJIJIIJI);
                builder.setUseDefaultView(false);
                builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI, R.color.__res_0x7f06012a));
                builder.setNeedArrow(true);
                builder.setView(viewInflate);
                builder.setNeedShadow(true);
                builder.LJJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI, R.color.__res_0x7f06161f);
                DuxPopover duxPopoverBuild = builder.build();
                TimonTransmit.android_view_View_postDelayed(viewInflate, new Runnable() { // from class: X.0WNV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                        View view2 = viewInflate;
                        if ((view2 instanceof ViewGroup) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) view2, 0)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.sendAccessibilityEvent(128);
                        }
                    }
                }, 500L);
                duxPopoverBuild.setEnableAutoDismiss(false);
                ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20(duxPopoverBuild, 597);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.e8m);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    User user3 = pandaNickNameUser2.f;
                    if (user3 != null && (remarkName3 = user3.getRemarkName()) != null && remarkName3.length() != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    ViewExtentionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z2);
                    if (z2) {
                        ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS493S0200000_20((C10IO) pandaNickNameUser2, (C10IO) aLambdaS851S0100000_20, (Function0<Unit>) 74));
                    }
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._4vo_res_0x7f0ac813);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    User user4 = pandaNickNameUser2.f;
                    if (user4 != null && (remarkName2 = user4.getRemarkName()) != null && !StringsKt__StringsKt.isBlank(remarkName2) && (user2 = pandaNickNameUser2.f) != null && (nickname = user2.getNickname()) != null && !StringsKt__StringsKt.isBlank(nickname)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ViewExtentionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, z);
                    if (z && (user = pandaNickNameUser2.f) != null) {
                        ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS243S0300000_20((C10IO) pandaNickNameUser2, (C10IO) aLambdaS851S0100000_20, (Function0<Unit>) user, (User) 19));
                    }
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hhd);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                    User user5 = pandaNickNameUser2.f;
                    if (user5 != null && (remarkName = user5.getRemarkName()) != null && remarkName.length() != 0) {
                        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.hhe);
                        if (appCompatImageView != null) {
                            appCompatImageView.setContentDescription("修改备注");
                            appCompatImageView.setImageResource(R.drawable.__res_0x7f082b0f);
                        }
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.hhf);
                        if (textView2 != null) {
                            textView2.setText("修改备注");
                        }
                    }
                    ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ALambdaS493S0200000_20((C10IO) pandaNickNameUser2, (C10IO) aLambdaS851S0100000_20, (Function0<Unit>) 75));
                }
                if ((view instanceof TextView) && (textView = (TextView) view) != null) {
                    paint = textView.getPaint();
                } else {
                    paint = null;
                }
                int width = view.getWidth();
                if (paint == null) {
                    lineWidth = 0.0f;
                } else {
                    lineWidth = StaticLayout.Builder.obtain(name, 0, name.length(), paint, width).build().getLineWidth(0);
                }
                pandaNickNameUser2.h = duxPopoverBuild;
                TrackerAttributionWrapper.mobClickHelperOnEventV3("others_homepage_name_panel_show", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_user_id", uid)), "com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickName", "com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickName", "showPop", "(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;)V", "0");
                duxPopoverBuild.show(view, 80, false, 0.0f, (((int) lineWidth) / 2) - iLIZJ, 0);
            }
        } else {
            ((PandaNickNameUser) aLambdaS102S1200000_20.l2).LJJLJLI("click_name");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS102S1200000_20 aLambdaS102S1200000_20, Object obj) throws Throwable {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i2;
        LinearLayout linearLayout;
        SideBarNestedScrollView sideBarNestedScrollView;
        ViewGroup viewGroup;
        C395330FVg c395330FVgLIZIZ = C852830XQw.LIZIZ();
        if (c395330FVgLIZIZ != null) {
            c395330FVgLIZIZ.LIZIZ("thread_switch");
        }
        HomeSideBarLogicManager homeSideBarLogicManager = (HomeSideBarLogicManager) aLambdaS102S1200000_20.l2;
        if (homeSideBarLogicManager.K < 6 && homeSideBarLogicManager.a.getActivity() != null && !((HomeSideBarLogicManager) aLambdaS102S1200000_20.l2).a.isDestroyed()) {
            if (((HomeSideBarLogicManager) aLambdaS102S1200000_20.l2).r) {
                C395330FVg c395330FVgLIZIZ2 = C852830XQw.LIZIZ();
                if (c395330FVgLIZIZ2 != null) {
                    c395330FVgLIZIZ2.LIZJ("dispatch_create");
                }
                ((HomeSideBarLogicManager) aLambdaS102S1200000_20.l2).b.LJIILIIL();
                C395330FVg c395330FVgLIZIZ3 = C852830XQw.LIZIZ();
                if (c395330FVgLIZIZ3 != null) {
                    c395330FVgLIZIZ3.LIZIZ("dispatch_create");
                }
                final HomeSideBarLogicManager homeSideBarLogicManager2 = (HomeSideBarLogicManager) aLambdaS102S1200000_20.l2;
                HomeSideBarContainerViewModel homeSideBarContainerViewModel = null;
                if (!homeSideBarLogicManager2.q && (i = homeSideBarLogicManager2.K) >= 2 && i < 5) {
                    homeSideBarLogicManager2.q = true;
                    ViewGroup viewGroup2 = homeSideBarLogicManager2.P;
                    if (SideBarLoadOptV1AB.LIZ()) {
                        AbsNitaView absNitaView = (AbsNitaView) Nita.INSTANCE.getNitaView("SideBarContainerNitaView");
                        FragmentActivity fragmentActivityRequireActivity = homeSideBarLogicManager2.a.requireActivity();
                        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = absNitaView.getView(R.layout.__res_0x7f0d15a4, fragmentActivityRequireActivity, true);
                        if (viewGroup2 != null) {
                            viewGroup2.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        }
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(homeSideBarLogicManager2.a.requireContext()), R.layout.__res_0x7f0d15a3, viewGroup2, true);
                    }
                    C1BQX.LIZIZ.LIZLLL("HomeSideBarLogicManager", "initRootView");
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d0e);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    HomeSideBarContainerViewModel homeSideBarContainerViewModel2 = homeSideBarLogicManager2.d;
                    if (homeSideBarContainerViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                        homeSideBarContainerViewModel2 = null;
                    }
                    if (homeSideBarContainerViewModel2.kl1()) {
                        if (HomeSideBarDarkBgSetting.LIZ()) {
                            i2 = R.color.__res_0x7f060e02;
                        } else {
                            i2 = R.color.__res_0x7f060e01;
                        }
                    } else {
                        i2 = R.color.__res_0x7f060e03;
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(homeSideBarLogicManager2.a.requireContext(), i2));
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.emv)) != null) {
                        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = DuxUnitExtensionKt.dp2px(C849830XFi.LJI());
                        ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = DuxUnitExtensionKt.dp2px(C849830XFi.LJI());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, linearLayout.getLayoutParams());
                    } else {
                        linearLayout = null;
                    }
                    homeSideBarLogicManager2.h = linearLayout;
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
                        viewGroup.setDescendantFocusability(393216);
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._00y_res_0x7f0aafb6);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new LinearLayout.LayoutParams(-1, UIUtils.getStatusBarHeight(homeSideBarLogicManager2.a.getContext())));
                        }
                        sideBarNestedScrollView = (SideBarNestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sr_);
                    } else {
                        sideBarNestedScrollView = null;
                    }
                    homeSideBarLogicManager2.u = sideBarNestedScrollView;
                    if (sideBarNestedScrollView != null) {
                        sideBarNestedScrollView.setScrollStateChangedListener(new C0XJU() { // from class: X.0XRU
                            @Override // X.C0XJU
                            public final void onStateChanged(int i3) {
                                if (i3 == 2) {
                                    homeSideBarLogicManager2.LIZLLL();
                                }
                            }
                        });
                    }
                }
                HomeSideBarLogicManager homeSideBarLogicManager3 = (HomeSideBarLogicManager) aLambdaS102S1200000_20.l2;
                HomeSideBarContainerViewModel homeSideBarContainerViewModel3 = homeSideBarLogicManager3.d;
                if (homeSideBarContainerViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                } else {
                    homeSideBarContainerViewModel = homeSideBarContainerViewModel3;
                }
                homeSideBarLogicManager3.LJIL(homeSideBarContainerViewModel.bl1());
                DoubleColorBallAnimationView doubleColorBallAnimationView = ((HomeSideBarLogicManager) aLambdaS102S1200000_20.l2).k;
                if (doubleColorBallAnimationView != null) {
                    doubleColorBallAnimationView.stopAnimate();
                }
                DoubleColorBallAnimationView doubleColorBallAnimationView2 = ((HomeSideBarLogicManager) aLambdaS102S1200000_20.l2).k;
                if (doubleColorBallAnimationView2 != null) {
                    doubleColorBallAnimationView2.setVisibility(8);
                }
                C1BQX c1bqx = C1BQX.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadView from:");
                sb.append(aLambdaS102S1200000_20.s0);
                sb.append(" end");
                c1bqx.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb));
            }
            C395330FVg c395330FVgLIZIZ4 = C852830XQw.LIZIZ();
            if (c395330FVgLIZIZ4 != null) {
                c395330FVgLIZIZ4.LIZIZ("load_page_view_all");
            }
            Runnable runnable = (Runnable) aLambdaS102S1200000_20.l1;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            C1BQX c1bqx2 = C1BQX.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadView from:");
            sb2.append(aLambdaS102S1200000_20.s0);
            sb2.append(" failed by destroy");
            c1bqx2.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S1200000_20(DmtTextView dmtTextView, com.ss.android.ugc.aweme.newdetail.component.feed.coi.CoiDoubleUICell coiDoubleUICell, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = dmtTextView;
        this.l2 = coiDoubleUICell;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S1200000_20(DuxTextView duxTextView, CoiDoubleUICell coiDoubleUICell, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = duxTextView;
        this.l2 = coiDoubleUICell;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S1200000_20(Map map, Throwable th, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = map;
        this.l2 = th;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S1200000_20(MPFHomeControllerGuideComponent$controllerStateListener$1 mPFHomeControllerGuideComponent$controllerStateListener$1, String str, C854540XXl c854540XXl, int i) {
        super(1);
        this.$t = i;
        this.l2 = mPFHomeControllerGuideComponent$controllerStateListener$1;
        this.s0 = str;
        this.l1 = c854540XXl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S1200000_20(Context context, String str, GameOrientation gameOrientation, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
        this.l2 = gameOrientation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S1200000_20(PandaNickNameUser pandaNickNameUser, User user, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = pandaNickNameUser;
        this.l1 = user;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S1200000_20(GeneralNotificationButtonView generalNotificationButtonView, C0X2F c0x2f, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = generalNotificationButtonView;
        this.l1 = c0x2f;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S1200000_20(HomeSideBarLogicManager homeSideBarLogicManager, String str, Runnable runnable, int i) {
        super(1);
        this.$t = i;
        this.l2 = homeSideBarLogicManager;
        this.s0 = str;
        this.l1 = runnable;
    }
}
