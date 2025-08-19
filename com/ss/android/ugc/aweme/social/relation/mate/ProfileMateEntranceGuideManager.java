package com.ss.android.ugc.aweme.social.relation.mate;

import X.C015X;
import X.C0G0D;
import X.C1280360jJX;
import X.C19362310iI;
import X.C19396610np;
import X.C19428310sw;
import X.C19431410tR;
import X.C19431510tS;
import X.C19431610tT;
import X.C1D5L;
import X.C208200kP;
import X.C856600XcF;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.friends.model.ProfileMateEntranceGuideParams;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import com.ss.android.ugc.aweme.social.relation.experiment.ProfileMateEntranceGuideConfigSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS119S1200000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class ProfileMateEntranceGuideManager {
    public static final MutableLiveData<Unit> LJ = new MutableLiveData<>();
    public final ProfileBubbleManager LIZ;
    public DuxPopover LIZIZ;
    public DuxPopover LIZJ;
    public boolean LIZLLL;

    public final DuxPopover LJI() {
        ProfileBubbleManager profileBubbleManager = this.LIZ;
        if (profileBubbleManager.LIZIZ) {
            Companion.LIZIZ("show bubble failed, other showing");
            return null;
        }
        profileBubbleManager.LIZIZ = true;
        return LIZLLL(new ALambdaS922S0100000_38(this, 891), false);
    }

    public final DuxPopover LJII() {
        ProfileBubbleManager profileBubbleManager = this.LIZ;
        if (profileBubbleManager.LIZIZ) {
            Companion.LIZIZ("show bubble failed, other showing");
            return null;
        }
        profileBubbleManager.LIZIZ = true;
        return LJ(new ALambdaS922S0100000_38(this, 892));
    }

    public static final class Companion {
        public static boolean LIZ() {
            if (C015X.LIZ() != 0 && C19362310iI.LIZIZ.LJIIIIZZ()) {
                if (AccountProxyService.userService().isLogin()) {
                    return true;
                }
                LIZIZ("show bubble failed, not login");
                return false;
            }
            LIZIZ("exp off");
            return false;
        }

        public static void LIZIZ(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            RelationLog.i("ProfileMateEntranceGuideManager", msg);
            if (ABManager.getInstance().getIntValue(true, "profile_mate_entrance_guide_toast_debug", 31744, 0) != 1) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new ProfileMateEntranceGuideManager$Companion$log$1(msg, null), 2, null);
        }
    }

    public ProfileMateEntranceGuideManager(ProfileBubbleManager profileBubbleManager) {
        Intrinsics.checkNotNullParameter(profileBubbleManager, "profileBubbleManager");
        this.LIZ = profileBubbleManager;
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMateGuideDismissEvent(C19396610np event) {
        Boolean boolValueOf;
        DuxPopover duxPopover;
        Intrinsics.checkNotNullParameter(event, "event");
        DuxPopover duxPopover2 = this.LIZIZ;
        if (duxPopover2 != null) {
            boolValueOf = Boolean.valueOf(duxPopover2.isShowing());
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf) && (duxPopover = this.LIZIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }

    public final void LJFF(C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        if (this.LIZ.LIZIZ) {
            Companion.LIZIZ("show bubble failed, other showing");
            wrapper.LIZJ();
            return;
        }
        this.LIZ.LIZIZ = true;
        if (C208200kP.LIZ()) {
            LIZLLL(new ALambdaS511S0200000_38(this, wrapper, 153), true);
            return;
        }
        if (C19431510tS.LJFF.LIZIZ()) {
            LIZLLL(new ALambdaS511S0200000_38(this, wrapper, 154), false);
        } else if (C19431610tT.LJFF.LIZIZ()) {
            LJ(new ALambdaS511S0200000_38(this, wrapper, 155));
        } else {
            wrapper.LIZJ();
            this.LIZ.LIZIZ = false;
        }
    }

    public final DuxPopover LIZIZ(final C19428310sw c19428310sw) {
        DuxPopover duxPopoverBuild;
        Companion.LIZIZ("show bubble");
        if (C208200kP.LIZ()) {
            View view = c19428310sw.LIZIZ;
            Activity activity = c19428310sw.LIZ;
            View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d2b61, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
            builder.setUseDefaultView(false);
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f06012a));
            builder.setNeedArrow(true);
            builder.setView(viewInflate);
            builder.setNeedShadow(true);
            builder.LJJIII = 40.0f;
            builder.LIZLLL(0.0f, 12.0f);
            builder.LJJIIJZLJL = true;
            builder.LJJIJLIJ = true;
            builder.LIZIZ = c19428310sw.LJII;
            builder.LJJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f06160c);
            builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.10tQ
                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                public final void bubbleDismiss() {
                    C19428310sw c19428310sw2 = c19428310sw;
                    if (!c19428310sw2.LJII) {
                        this.LIZIZ = null;
                    }
                    Function1<Boolean, Unit> function1 = c19428310sw2.LJIIIIZZ;
                    if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                    }
                }
            });
            duxPopoverBuild = builder.build();
            duxPopoverBuild.setEnableAutoDismiss(false);
            if (!c19428310sw.LJII) {
                this.LIZIZ = duxPopoverBuild;
            }
            ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(duxPopoverBuild, 755);
            String str = c19428310sw.LIZJ;
            String str2 = c19428310sw.LIZLLL;
            String str3 = c19428310sw.LJ;
            String str4 = c19428310sw.LJI;
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hor);
            if (textView != null) {
                textView.setText(str);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ke_);
            if (textView2 != null) {
                textView2.setText(str2);
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kce);
            if (textView3 != null) {
                textView3.setText(str3);
                ViewExtensionFunctionsKt.onDebounceClick(500L, textView3, new ALambdaS119S1200000_38((Function0) aLambdaS869S0100000_38, (Function0<Unit>) this, (ProfileMateEntranceGuideManager) str4, (String) 11));
            }
            LIZJ(activity, view, duxPopoverBuild);
        } else {
            View view2 = c19428310sw.LIZIZ;
            Activity activity2 = c19428310sw.LIZ;
            String str5 = c19428310sw.LJFF;
            DuxPopover.Builder builder2 = new DuxPopover.Builder(activity2);
            builder2.setUseDefaultView(true);
            builder2.setAutoDismissDelayMillis(5000L);
            builder2.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity2, R.color.__res_0x7f0601d2));
            builder2.setNeedArrow(true);
            builder2.setBubbleText(str5);
            builder2.setTextSize(14.0f);
            builder2.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.10tP
                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                public final void bubbleDismiss() {
                    C19428310sw c19428310sw2 = c19428310sw;
                    if (!c19428310sw2.LJII) {
                        this.LIZIZ = null;
                    }
                    Function1<Boolean, Unit> function1 = c19428310sw2.LJIIIIZZ;
                    if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                    }
                }
            });
            duxPopoverBuild = builder2.build();
            duxPopoverBuild.setEnableAutoDismiss(true);
            if (!c19428310sw.LJII) {
                this.LIZIZ = duxPopoverBuild;
            }
            LIZJ(activity2, view2, duxPopoverBuild);
        }
        this.LIZJ = duxPopoverBuild;
        this.LIZLLL = false;
        return duxPopoverBuild;
    }

    public final DuxPopover LJ(Function1<? super Boolean, Unit> dismissCallBack) {
        View viewLIZ;
        boolean z;
        Context context;
        Activity activityLIZIZ;
        String strLJFF;
        String strLJ;
        String strLIZ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(dismissCallBack, "dismissCallBack");
        ProfileMateEntranceGuideParams profileMateEntranceGuideParams = (ProfileMateEntranceGuideParams) PopViewManager.LIZLLL("ProfileMateEntranceGuideRegistry");
        if (profileMateEntranceGuideParams != null) {
            viewLIZ = profileMateEntranceGuideParams.LIZ();
            if (viewLIZ != null && (context = viewLIZ.getContext()) != null && (activityLIZIZ = C1280360jJX.LIZIZ(context)) != null) {
                ((C1D5L) C19431610tT.LJFF.LJ.getValue()).trigger();
                LIZ("mutual", "show");
                C19431410tR c19431410tRLIZIZ = ProfileMateEntranceGuideConfigSettings.LIZ().LIZIZ();
                if (c19431410tRLIZIZ == null || (strLJFF = c19431410tRLIZIZ.LJFF()) == null) {
                    strLJFF = "想要查看互关的人？";
                }
                C19431410tR c19431410tRLIZIZ2 = ProfileMateEntranceGuideConfigSettings.LIZ().LIZIZ();
                if (c19431410tRLIZIZ2 == null || (strLJ = c19431410tRLIZIZ2.LJ()) == null) {
                    strLJ = "点击「关注 - 互相关注」找到互关的人";
                }
                C19431410tR c19431410tRLIZIZ3 = ProfileMateEntranceGuideConfigSettings.LIZ().LIZIZ();
                if (c19431410tRLIZIZ3 == null || (strLIZ = c19431410tRLIZIZ3.LIZ()) == null) {
                    strLIZ = "我知道了";
                }
                C19431410tR c19431410tRLIZIZ4 = ProfileMateEntranceGuideConfigSettings.LIZ().LIZIZ();
                if (c19431410tRLIZIZ4 == null || (strLIZIZ = c19431410tRLIZIZ4.LIZIZ()) == null) {
                    strLIZIZ = "互相关注的人展示在这里";
                }
                return LIZIZ(new C19428310sw(activityLIZIZ, viewLIZ, strLJFF, strLJ, strLIZ, strLIZIZ, "mutual", false, dismissCallBack));
            }
        } else {
            viewLIZ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show bubble failed, activity: null ,anchor is null = ");
        if (viewLIZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        Companion.LIZIZ(StringBuilderCache.release(sb));
        dismissCallBack.invoke(Boolean.FALSE);
        return null;
    }

    public static void LIZ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", str);
        eventMapBuilderNewBuilder.appendParam("action_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_mutual_alienated_bubble", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.relation.mate.ProfileMateEntranceGuideManager", "com.ss.android.ugc.aweme.social.relation.mate.ProfileMateEntranceGuideManager", "mobBubble", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final DuxPopover LIZLLL(Function1 dismissCallBack, boolean z) {
        View viewLIZIZ;
        boolean z2;
        Context context;
        Activity activityLIZIZ;
        String strLJFF;
        String strLJ;
        String strLIZ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(dismissCallBack, "dismissCallBack");
        ProfileMateEntranceGuideParams profileMateEntranceGuideParams = (ProfileMateEntranceGuideParams) PopViewManager.LIZLLL("ProfileMateEntranceGuideRegistry");
        if (profileMateEntranceGuideParams != null) {
            viewLIZIZ = profileMateEntranceGuideParams.LIZIZ();
            if (viewLIZIZ != null && (context = viewLIZIZ.getContext()) != null && (activityLIZIZ = C1280360jJX.LIZIZ(context)) != null) {
                ((C1D5L) C19431510tS.LJFF.LJ.getValue()).trigger();
                LIZ("friend", "show");
                C19431410tR c19431410tRLIZ = ProfileMateEntranceGuideConfigSettings.LIZ().LIZ();
                if (c19431410tRLIZ == null || (strLJFF = c19431410tRLIZ.LJFF()) == null) {
                    strLJFF = "关于「朋友」入口";
                }
                C19431410tR c19431410tRLIZ2 = ProfileMateEntranceGuideConfigSettings.LIZ().LIZ();
                if (c19431410tRLIZ2 == null || (strLJ = c19431410tRLIZ2.LJ()) == null) {
                    strLJ = "申请并验证通过的朋友将展示在这里";
                }
                C19431410tR c19431410tRLIZ3 = ProfileMateEntranceGuideConfigSettings.LIZ().LIZ();
                if (c19431410tRLIZ3 == null || (strLIZ = c19431410tRLIZ3.LIZ()) == null) {
                    strLIZ = "我知道了";
                }
                C19431410tR c19431410tRLIZ4 = ProfileMateEntranceGuideConfigSettings.LIZ().LIZ();
                if (c19431410tRLIZ4 == null || (strLIZIZ = c19431410tRLIZ4.LIZIZ()) == null) {
                    strLIZIZ = "申请并验证通过的朋友展示在这里";
                }
                return LIZIZ(new C19428310sw(activityLIZIZ, viewLIZIZ, strLJFF, strLJ, strLIZ, strLIZIZ, "friend", z, dismissCallBack));
            }
        } else {
            viewLIZIZ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show bubble failed, activity: null ,anchor is null = ");
        if (viewLIZIZ == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        Companion.LIZIZ(StringBuilderCache.release(sb));
        dismissCallBack.invoke(Boolean.FALSE);
        return null;
    }

    public static void LIZJ(Activity activity, View view, DuxPopover duxPopover) {
        float screenWidth;
        Rect rect = new Rect();
        duxPopover.LJII(view, 80, true, rect);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - DuxPopoverLayout.C;
        int i = rect.left;
        if (i < iRoundToInt) {
            screenWidth = iRoundToInt - i;
        } else {
            screenWidth = 0.0f;
        }
        if (rect.right > UIUtils.getScreenWidth(activity) - iRoundToInt) {
            screenWidth = (UIUtils.getScreenWidth(activity) - iRoundToInt) - rect.right;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("尺寸: xOffset:");
        sb.append(screenWidth);
        Companion.LIZIZ(StringBuilderCache.release(sb));
        duxPopover.show(view, 80, true, 0.0f - screenWidth, (int) screenWidth, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }
}
