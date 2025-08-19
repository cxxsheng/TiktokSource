package com.ss.android.ugc.aweme.profile.panda;

import X.AnonymousClass1164;
import X.C00D2;
import X.C00EB;
import X.C015X;
import X.C098S;
import X.C0M1D;
import X.C0W44;
import X.C1072340du1;
import X.C10HS;
import X.C10IS;
import X.C10RI;
import X.C10TV;
import X.C10W6;
import X.C10YX;
import X.C1214150hak;
import X.C16EO;
import X.C192241102q;
import X.C19295010Tx;
import X.C19305810Yb;
import X.C19362310iI;
import X.C19391710n2;
import X.C19427610sp;
import X.C19471010zp;
import X.C3174014v;
import X.C564520LyJ;
import X.C985103mQ;
import X.InterfaceC19305910Yc;
import X.InterfaceC2209471BSs;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS125S0100000_38;
import Y.AObjectS175S0100000_38;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Looper;
import android.os.Trace;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.OnPreDrawFix;
import com.ss.android.ugc.aweme.experiment.ProfileHeaderSpaceUIOptExp;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.framework.services.IFansManagerService;
import com.ss.android.ugc.aweme.friends.model.HomepageFriendInfo;
import com.ss.android.ugc.aweme.friends.model.ProfileMateEntranceGuideParams;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.profile.IFollowRelationService;
import com.ss.android.ugc.aweme.profile.experiment.ProfileHomePageShowWeakenFansSettings;
import com.ss.android.ugc.aweme.profile.follower.FollowerNoticeHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.VisitorViewModel;
import com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea;
import com.ss.android.ugc.aweme.profile.panda.beats.FollowerNoticeBeats;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.social.relation.experiment.NegativeAccountFansListToastSettings;
import com.ss.android.ugc.aweme.social.relation.mate.ProfileMateEntranceGuideManager;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ProfileNewFollowerNotice;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PandaHeaderValueArea extends C10TV implements Observer<PandaEventViewModel.PageVisibleChangedEvent> {
    public ViewGroup A;
    public TextView B;
    public ViewGroup C;
    public TextView D;
    public TextView E;
    public boolean G;
    public boolean H;
    public final CompositeDisposable H0;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public TextView f11809J;
    public User L;
    public String L0;
    public int M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f11810O;
    public boolean P;
    public final ProfileMateEntranceGuideParams Q;
    public final CoroutineScope R;
    public InterfaceC19305910Yc S;
    public InterfaceC19305910Yc T;
    public int U;
    public int V;
    public DuxTextView W;

    /* renamed from: X, reason: collision with root package name */
    public DuxBadgeView f11811X;

    /* renamed from: Y, reason: collision with root package name */
    public int f11812Y;
    public final C10YX Z;
    public LinearLayout s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f11814t;
    public ViewGroup u;
    public TextView v;
    public TextView w;
    public TextView x;
    public TextView y;
    public ViewGroup z;
    public final String d = "PandaHeaderInfoArea";
    public View[] e = new View[0];
    public TextView[] f = new TextView[0];
    public TextView[] g = new TextView[0];
    public final String h = "click_personal_data_infor";
    public final String i = "data_name";
    public final String j = "show_personal_data_infor";
    public final String k = "homepage_friends_show";
    public final String l = "homepage_friends_click";

    /* renamed from: m, reason: collision with root package name */
    public final String f11813m = "uid";
    public final String n = "enter_from";
    public final String o = "friends_count";
    public final String p = "friends_place";
    public final String q = "personal_homepage";
    public final String r = "left";
    public final HomepageFriendInfo F = new HomepageFriendInfo();
    public final String K = "";

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.s;
    }

    public final boolean LJJZZIII() {
        if (LJJJLIIL()) {
            Lazy lazy = ProfileHomePageShowWeakenFansSettings.LIZ;
            return ((Boolean) ProfileHomePageShowWeakenFansSettings.LIZ.getValue()).booleanValue();
        }
        return true;
    }

    public static String LJLIIL() {
        if (FollowerNoticeHelper.LIZIZ() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('+');
            sb.append(RangesKt___RangesKt.coerceAtMost(FollowerNoticeHelper.LIZIZ(), SettingsManager.getInstance().getIntValue("new_fans_count_maximum", 99)));
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public static boolean LLD() {
        if (!FollowerNoticeBeats.LJ.LIZIZ()) {
            boolean z = FollowerNoticeHelper.LIZ;
            ALog.i("FollowerNotice", "shouldFollowerNoticeShow Beats.isAvailable()==false");
            return false;
        }
        if (FollowerNoticeHelper.LIZIZ() <= 0) {
            ALog.i("FollowerNotice", "shouldFollowerNoticeShow count <= 0");
            return false;
        }
        User curUser = AccountProxyService.get().userService().getCurUser();
        if (curUser == null || !curUser.isSecret()) {
            return true;
        }
        ALog.i("FollowerNotice", "shouldFollowerNoticeShow isSecret");
        return false;
    }

    public final void LJLJJLL() {
        boolean z = FollowerNoticeHelper.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerNoticeShowing ");
        sb.append(false);
        ALog.i("FollowerNotice", StringBuilderCache.release(sb));
        FollowerNoticeHelper.LIZIZ = false;
        this.L0 = null;
        DuxTextView duxTextView = this.W;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        DuxBadgeView duxBadgeView = this.f11811X;
        if (duxBadgeView != null) {
            duxBadgeView.setVisibility(8);
        }
    }

    public final boolean LJLL() {
        if (!LJJJLIIL() && AccountProxyService.userService().isLogin() && AccountProxyService.userService().getCurUser().getNegativeTag() != 0) {
            return true;
        }
        return false;
    }

    public final boolean LJLLI() {
        if (C3174014v.LIZ()) {
            return true;
        }
        if (C015X.LIZ() != 0 && C19362310iI.LIZIZ.LJIIIIZZ() && this.F.LIZLLL() && this.F.LIZ() == 1 && LJJJLIIL()) {
            return true;
        }
        return false;
    }

    public final void LJZL() {
        String str;
        if (!LJJJLIIL()) {
            str = " ";
        } else {
            str = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        TextView textView = this.v;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.w;
        if (textView2 != null) {
            textView2.setText(str);
        }
        TextView textView3 = this.x;
        if (textView3 != null) {
            textView3.setText(str);
        }
        TextView textView4 = this.E;
        if (textView4 != null) {
            textView4.setText(str);
        }
    }

    public final void LLFZ() {
        if (!LJJJLIIL()) {
            return;
        }
        PopViewManager.LJIIIIZZ(LJJJIL(), new String[]{"ProfileMateEntranceGuideRegistry"}, new ALambdaS869S0100000_38(this, 555));
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            ProfileMateEntranceGuideManager.LJ.setValue(Unit.INSTANCE);
        } else {
            ProfileMateEntranceGuideManager.LJ.postValue(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.10YX] */
    public PandaHeaderValueArea() {
        PandaViewUtils.LJIIL(360.0f);
        PandaViewUtils.LJIIL(320.0f);
        PandaViewUtils.LJIIL(28.0f);
        this.Q = new ProfileMateEntranceGuideParams(0);
        this.R = CoroutineScopeKt.MainScope();
        this.U = -1;
        this.V = -1;
        this.Z = new C0W44() { // from class: X.10YX
            @Override // X.C0W44
            public final void LIZ(int i, long j) {
                User user = this.LIZ.L;
                if (user != null) {
                    user.profileNewFollowerNotice = new ProfileNewFollowerNotice(Integer.valueOf(i), Long.valueOf(j));
                }
                this.LIZ.getClass();
                if (!PandaHeaderValueArea.LLD()) {
                    this.LIZ.LJLJJLL();
                } else {
                    this.LIZ.LLF();
                    this.LIZ.LJJZ();
                }
            }
        };
        this.H0 = new CompositeDisposable();
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        String string;
        LJZL();
        LL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.K);
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI == null || (string = fragmentActivityLJJIJIIJI.getString(R.string.__res_0x7f1131d3)) == null) {
            string = "";
        }
        sb.append(string);
        String strRelease = StringBuilderCache.release(sb);
        TextView textView = this.y;
        if (textView != null) {
            textView.setText(strRelease);
        }
        ViewGroup viewGroup = this.u;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS40S0100000_2(this, 3493));
        }
        this.P = false;
        this.L = null;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, X.0fga] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, X.10Yl] */
    public final void LJJZ() {
        LinearLayout linearLayout = this.s;
        final ViewTreeObserver viewTreeObserver = null;
        if (linearLayout != null) {
            viewTreeObserver = linearLayout.getViewTreeObserver();
        }
        if (this.f11810O) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new ViewTreeObserver.OnPreDrawListener() { // from class: X.10Yl
                /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean onPreDraw() {
                    /*
                        Method dump skipped, instructions count: 365
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnPreDrawListenerC19306810Yl.onPreDraw():boolean");
                }
            };
            ViewTreeObserver viewTreeObserverLJLIL = LJLIL(viewTreeObserver);
            if (viewTreeObserverLJLIL != null && viewTreeObserverLJLIL.isAlive()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserverLJLIL, (ViewTreeObserver.OnPreDrawListener) objectRef.element);
                return;
            }
            return;
        }
        if (C00EB.LIZ) {
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = new ViewTreeObserver.OnPreDrawListener() { // from class: X.0fga
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    ViewTreeObserver viewTreeObserverLJLIL2 = this.a.LJLIL(viewTreeObserver);
                    if (viewTreeObserverLJLIL2 != null && viewTreeObserverLJLIL2.isAlive()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserverLJLIL2, objectRef2.element);
                    }
                    boolean z = !this.a.LJLIIIL();
                    if (!z) {
                        String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1140890fga.class.getName());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("predraw false ");
                        sb.append(strCheckClassName);
                        Trace.beginSection(StringBuilderCache.release(sb));
                        OnPreDrawLancet.cancelCount++;
                        C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("predraw false ");
                        sb2.append(strCheckClassName);
                        ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                        if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                            OnPreDrawLancet.cancelCount = 0;
                            int i = OnPreDrawLancet.reportCount;
                            OnPreDrawLancet.reportCount = i + 1;
                            if (i % ReportExperiment.MASK_REPORT == 0) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("OnPreDrawLancet ");
                                sb3.append(strCheckClassName);
                                Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                                FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                            }
                        }
                        Trace.endSection();
                        return z;
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return z;
                }
            };
            ViewTreeObserver viewTreeObserverLJLIL2 = LJLIL(viewTreeObserver);
            if (viewTreeObserverLJLIL2 != null && viewTreeObserverLJLIL2.isAlive()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserverLJLIL2, (ViewTreeObserver.OnPreDrawListener) objectRef2.element);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.s;
        if (linearLayout2 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(linearLayout2, new Runnable() { // from class: X.0fgb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJLIIIL();
            }
        });
    }

    public final void LJLLILLLL() {
        ViewGroup.LayoutParams layoutParams;
        int iLIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        try {
            DuxBadgeView duxBadgeView = this.f11811X;
            RelativeLayout.LayoutParams layoutParams2 = null;
            if (duxBadgeView != null) {
                layoutParams = duxBadgeView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams) != null) {
                layoutParams2.addRule(17, this.U);
                layoutParams2.addRule(6, this.U);
            }
            int i = this.U;
            if (i != R.id._3_y_res_0x7f0ac456) {
                if (layoutParams2 != null) {
                    LinearLayout linearLayout = this.s;
                    if (linearLayout != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, i)) != null) {
                        iLIZ = LayoutParamExtensionsKt.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    } else {
                        iLIZ = 0;
                    }
                    layoutParams2.setMarginStart(-(iLIZ + this.f11812Y));
                }
            } else if (layoutParams2 != null) {
                layoutParams2.setMarginStart(-this.f11812Y);
            }
            DuxBadgeView duxBadgeView2 = this.f11811X;
            if (duxBadgeView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxBadgeView2, layoutParams2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.pan20", "layoutDotView", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LL() {
        int iLJIILIIL;
        int iLJIILIIL2;
        if (ProfileLargeFontRefineExp.LIZ()) {
            iLJIILIIL = ProfileLargeFontModeUtil.LIZ.LIZIZ(18, 2, 3);
        } else {
            ProfileLargeFontModeUtil.LIZ.getClass();
            iLJIILIIL = ProfileLargeFontModeUtil.LJIILIIL(18);
        }
        if (ProfileLargeFontRefineExp.LIZ()) {
            iLJIILIIL2 = ProfileLargeFontModeUtil.LIZ.LIZIZ(14, 1, 2);
        } else {
            ProfileLargeFontModeUtil.LIZ.getClass();
            iLJIILIIL2 = ProfileLargeFontModeUtil.LJIILIIL(14);
        }
        for (TextView textView : this.g) {
            if (textView != null) {
                textView.setTextSize(0, iLJIILIIL);
            }
        }
        for (TextView textView2 : this.f) {
            if (textView2 != null) {
                textView2.setTextSize(0, iLJIILIIL2);
            }
        }
    }

    public final void LJLJL() {
        C564520LyJ.LIZ(this.u);
        C564520LyJ.LIZ(this.A);
        C564520LyJ.LIZ(this.z);
        C564520LyJ.LIZ(this.C);
        this.g = new TextView[]{this.x, this.w, this.v, this.E};
        this.f = new TextView[]{this.y, this.B, this.f11809J, this.D};
        if (this.F.LIZJ()) {
            this.e = new View[]{this.u, this.z, this.A, this.C};
        } else {
            this.e = new View[]{this.u, this.C, this.z, this.A};
        }
        TextView[] textViewArr = this.g;
        if (textViewArr != null) {
            for (TextView textView : textViewArr) {
                if (textView != null) {
                    FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
                    if (C19305810Yb.LIZ == null) {
                        synchronized (C19305810Yb.class) {
                            if (C19305810Yb.LIZ == null) {
                                try {
                                    C19305810Yb.LIZ = ResourcesCompat.getFont(fragmentActivityLJJIJIIJI, R.font.__res_0x7f090005);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.pro263", "gtypdou2numexbol", "java/lang/Exception", ProfileManager.VERSION);
                                    PandaLog.LIZIZ("ProfileTypeFaceUtil", e.getMessage());
                                }
                            }
                        }
                    }
                    textView.setTypeface(C19305810Yb.LIZ, 0);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLF() {
        /*
            r5 = this;
            boolean r0 = com.ss.android.ugc.aweme.profile.follower.FollowerNoticeHelper.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "triggerNoticeShowing "
            r1.append(r0)
            r2 = 1
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "FollowerNotice"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            com.ss.android.ugc.aweme.profile.follower.FollowerNoticeHelper.LIZIZ = r2
            java.lang.String r4 = r5.L0
            java.lang.String r1 = LJLIIL()
            r3 = 0
            r0 = 2
            r2 = 0
            boolean r0 = kotlin.text.StringsKt.equals$default(r4, r1, r3, r0, r2)
            if (r0 != 0) goto L34
            boolean r0 = r5.LJJJLZIJ()
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.L
            com.ss.android.ugc.aweme.profile.follower.FollowerNoticeHelper.LJFF(r0)
        L34:
            com.bytedance.dux.text.DuxTextView r0 = r5.W
            if (r0 == 0) goto L9e
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
        L3c:
            boolean r0 = r1 instanceof android.widget.RelativeLayout.LayoutParams
            if (r0 == 0) goto L4c
            r2 = r1
            android.widget.RelativeLayout$LayoutParams r2 = (android.widget.RelativeLayout.LayoutParams) r2
            if (r2 == 0) goto L4c
            r1 = 17
            int r0 = r5.U
            r2.addRule(r1, r0)
        L4c:
            com.bytedance.dux.text.DuxTextView r0 = r5.W
            if (r0 == 0) goto L53
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r2)
        L53:
            r5.LJLLILLLL()
            int r1 = r5.U
            r0 = 2131412054(0x7f0ac456, float:1.844529E38)
            r2 = 8
            if (r1 != r0) goto L8f
            int r1 = com.ss.android.ugc.aweme.profile.follower.FollowerNoticeHelper.LIZIZ()
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.L
            if (r0 == 0) goto L8d
            int r0 = r0.getFollowerCount()
        L6b:
            if (r1 > r0) goto L8f
            com.bytedance.dux.text.DuxTextView r0 = r5.W
            if (r0 == 0) goto L74
            r0.setVisibility(r3)
        L74:
            com.bytedance.dux.text.DuxTextView r1 = r5.W
            if (r1 == 0) goto L7f
            java.lang.String r0 = LJLIIL()
            r1.setText(r0)
        L7f:
            com.bytedance.dux.badge.DuxBadgeView r0 = r5.f11811X
            if (r0 == 0) goto L86
            r0.setVisibility(r2)
        L86:
            java.lang.String r0 = LJLIIL()
            r5.L0 = r0
            return
        L8d:
            r0 = 0
            goto L6b
        L8f:
            com.bytedance.dux.badge.DuxBadgeView r0 = r5.f11811X
            if (r0 == 0) goto L96
            r0.setVisibility(r3)
        L96:
            com.bytedance.dux.text.DuxTextView r0 = r5.W
            if (r0 == 0) goto L86
            r0.setVisibility(r2)
            goto L86
        L9e:
            r1 = r2
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea.LLF():void");
    }

    public final boolean LJLIIIL() {
        float fMeasureText;
        TextPaint paint;
        float fMeasureText2;
        TextPaint paint2;
        int iLIZIZ;
        int iLIZJ;
        int paddingStart;
        int paddingRight;
        int iLIZIZ2;
        int iLIZJ2;
        int paddingStart2;
        int paddingRight2;
        int iLIZIZ3;
        int iLIZJ3;
        int paddingStart3;
        int paddingRight3;
        ViewGroup viewGroup = this.f11814t;
        if (viewGroup != null && viewGroup.getWidth() > 0) {
            LinearLayout linearLayout = this.s;
            Intrinsics.checkNotNull(linearLayout);
            int width = linearLayout.getWidth();
            LinearLayout linearLayout2 = this.s;
            Intrinsics.checkNotNull(linearLayout2);
            int paddingStart4 = width - linearLayout2.getPaddingStart();
            LinearLayout linearLayout3 = this.s;
            Intrinsics.checkNotNull(linearLayout3);
            int paddingEnd = ((paddingStart4 - linearLayout3.getPaddingEnd()) - C1214150hak.LIZIZ(viewGroup)) - C1214150hak.LIZJ(viewGroup);
            if (C00EB.LIZ) {
                paddingEnd -= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            if (viewGroup.getWidth() < paddingEnd) {
                return false;
            }
            int i = 0;
            for (View view : this.e) {
                if (view != null) {
                    iLIZIZ3 = C1214150hak.LIZIZ(view);
                } else {
                    iLIZIZ3 = 0;
                }
                int i2 = i + iLIZIZ3;
                if (view != null) {
                    iLIZJ3 = C1214150hak.LIZJ(view);
                } else {
                    iLIZJ3 = 0;
                }
                int i3 = i2 + iLIZJ3;
                if (view != null) {
                    paddingStart3 = view.getPaddingStart();
                } else {
                    paddingStart3 = 0;
                }
                int i4 = i3 + paddingStart3;
                if (view != null) {
                    paddingRight3 = view.getPaddingRight();
                } else {
                    paddingRight3 = 0;
                }
                i = i4 + paddingRight3;
            }
            for (TextView textView : this.g) {
                if (textView != null) {
                    iLIZIZ2 = C1214150hak.LIZIZ(textView);
                } else {
                    iLIZIZ2 = 0;
                }
                int i5 = i + iLIZIZ2;
                if (textView != null) {
                    iLIZJ2 = C1214150hak.LIZJ(textView);
                } else {
                    iLIZJ2 = 0;
                }
                int i6 = i5 + iLIZJ2;
                if (textView != null) {
                    paddingStart2 = textView.getPaddingStart();
                } else {
                    paddingStart2 = 0;
                }
                int i7 = i6 + paddingStart2;
                if (textView != null) {
                    paddingRight2 = textView.getPaddingRight();
                } else {
                    paddingRight2 = 0;
                }
                i = i7 + paddingRight2;
            }
            for (TextView textView2 : this.f) {
                if (textView2 != null) {
                    iLIZIZ = C1214150hak.LIZIZ(textView2);
                } else {
                    iLIZIZ = 0;
                }
                int i8 = i + iLIZIZ;
                if (textView2 != null) {
                    iLIZJ = C1214150hak.LIZJ(textView2);
                } else {
                    iLIZJ = 0;
                }
                int i9 = i8 + iLIZJ;
                if (textView2 != null) {
                    paddingStart = textView2.getPaddingStart();
                } else {
                    paddingStart = 0;
                }
                int i10 = i9 + paddingStart;
                if (textView2 != null) {
                    paddingRight = textView2.getPaddingRight();
                } else {
                    paddingRight = 0;
                }
                i = i10 + paddingRight;
            }
            TextView[] textViewArr = this.g;
            int length = textViewArr.length;
            int i11 = 0;
            float f = 0.0f;
            while (true) {
                CharSequence charSequence = "";
                if (i11 >= length) {
                    break;
                }
                TextView textView3 = textViewArr[i11];
                if (textView3 != null && (paint2 = textView3.getPaint()) != null) {
                    CharSequence text = textView3.getText();
                    if (text != null) {
                        charSequence = text;
                    }
                    fMeasureText2 = paint2.measureText(charSequence.toString());
                } else {
                    fMeasureText2 = 0.0f;
                }
                f += fMeasureText2;
                i11++;
            }
            for (TextView textView4 : this.f) {
                if (textView4 != null && (paint = textView4.getPaint()) != null) {
                    CharSequence text2 = textView4.getText();
                    if (text2 == null) {
                        text2 = "";
                    }
                    fMeasureText = paint.measureText(text2.toString());
                } else {
                    fMeasureText = 0.0f;
                }
                f += fMeasureText;
            }
            if (paddingEnd > 0 && f > 0.0f) {
                float f2 = (paddingEnd - i) / f;
                if (f2 > 0.0f && f2 < 1.0f) {
                    if (f2 <= 0.5f) {
                        String str = this.d;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("textSizeScale too much value is ");
                        sb.append(f2);
                        PandaLog.LIZIZ(str, StringBuilderCache.release(sb));
                        f2 = 0.5f;
                    }
                    for (TextView textView5 : this.g) {
                        if (textView5 != null) {
                            textView5.setTextSize(0, (float) Math.floor(textView5.getTextSize() * f2));
                        }
                    }
                    for (TextView textView6 : this.f) {
                        if (textView6 != null) {
                            textView6.setTextSize(0, (float) Math.floor(textView6.getTextSize() * f2));
                        }
                    }
                    return true;
                }
                String str2 = this.d;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("textSizeScale error value is ");
                sb2.append(f2);
                PandaLog.LIZIZ(str2, StringBuilderCache.release(sb2));
                return false;
            }
            String str3 = this.d;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("maxWidth error value is ");
            sb3.append(paddingEnd);
            PandaLog.LIZIZ(str3, StringBuilderCache.release(sb3));
            String str4 = this.d;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("totalMargins error value is ");
            sb4.append(i);
            PandaLog.LIZIZ(str4, StringBuilderCache.release(sb4));
            String str5 = this.d;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("textMeasureWidth error value is ");
            sb5.append(f);
            PandaLog.LIZIZ(str5, StringBuilderCache.release(sb5));
        }
        return false;
    }

    public final void LJLLLL() {
        String str;
        String uid;
        String str2;
        User user;
        User user2;
        User user3;
        String str3 = this.h;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIJL());
        if (LJJJLIIL()) {
            str = "profile_page";
        } else {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", str);
        eventMapBuilderNewBuilder.appendParam(this.i, "fans");
        User user4 = this.L;
        String string = null;
        if (user4 != null) {
            uid = user4.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "onFollowerClick", "(Landroid/view/View;)V", "0");
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI == null) {
            return;
        }
        boolean zLJIJ = C10W6.LJIJ(this.L);
        if (C19295010Tx.LJJIJ(this.L) && !LJJJLIIL()) {
            LLFII(fragmentActivityLJJIJIIJI, Integer.valueOf(R.string.__res_0x7f1170db), zLJIJ);
            return;
        }
        int followStatus = 0;
        if (C10W6.LJIJJ(this.L) && (((user = this.L) != null && (user.isBlock || user.isBlocked())) || (((user2 = this.L) != null && user2.getFollowStatus() == 0) || ((user3 = this.L) != null && user3.getFollowStatus() == 4)))) {
            LLFII(fragmentActivityLJJIJIIJI, Integer.valueOf(R.string.__res_0x7f1170d6), zLJIJ);
            return;
        }
        if (zLJIJ) {
            if (!C10W6.LJIJI(this.L)) {
                LLFII(fragmentActivityLJJIJIIJI, Integer.valueOf(R.string.__res_0x7f1170d9), zLJIJ);
                return;
            }
        } else if (C10W6.LJIILLIIL(this.L)) {
            LLFII(fragmentActivityLJJIJIIJI, Integer.valueOf(R.string.__res_0x7f1170d9), zLJIJ);
            return;
        }
        User user5 = this.L;
        if (user5 != null && Intrinsics.areEqual(user5.isBaned, Boolean.TRUE) && !LJJJLIIL()) {
            LLFII(fragmentActivityLJJIJIIJI, Integer.valueOf(R.string.__res_0x7f1170db), zLJIJ);
            return;
        }
        if (LJLL()) {
            String strReplace$default = (String) NegativeAccountFansListToastSettings.LIZ.getValue();
            if (strReplace$default != null && strReplace$default.length() != 0) {
                if (zLJIJ) {
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, "粉丝列表", "粉丝页面", false, 4, (Object) null);
                }
                DuxToast.showText(fragmentActivityLJJIJIIJI, strReplace$default);
                return;
            }
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            LLFII(fragmentActivityLJJIJIIJI, Integer.valueOf(R.string.__res_0x7f1170dd), zLJIJ);
            return;
        }
        if (LJJJLIIL()) {
            if (isViewValid()) {
                if (LJJJLL() && FollowerNoticeHelper.LIZLLL()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("clickFollowerNotice ");
                    sb.append(FollowerNoticeHelper.LIZIZ);
                    ALog.i("FollowerNotice", StringBuilderCache.release(sb));
                    FollowerNoticeBeats.LJ.LIZLLL();
                }
                User curUser = AccountProxyService.userService().getCurUser();
                Boolean cache = SharePrefCache.inst().getShowFansCard().getCache();
                MobClick mobClickObtain = MobClick.obtain();
                mobClickObtain.setEventName("click_fans_count");
                mobClickObtain.setLabelName("personal_homepage");
                EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
                if (C192241102q.LIZJ(curUser)) {
                    if (cache.booleanValue()) {
                        str2 = "show";
                    } else {
                        str2 = "hide";
                    }
                } else {
                    str2 = "null";
                }
                eventJsonBuilder.addValuePair("to_status", str2);
                mobClickObtain.setJsonObject(eventJsonBuilder.build());
                MobClickHelper.onEvent(mobClickObtain);
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("enter_from", "personal_homepage");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_fans_count", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "handleFollowerLayout", "()V", "0");
                FragmentActivity fragmentActivityLJJIJIIJI2 = LJJIJIIJI();
                if (fragmentActivityLJJIJIIJI2 != null) {
                    IFollowRelationService iFollowRelationService = C985103mQ.LIZ;
                    iFollowRelationService.LJJI(iFollowRelationService.LIZ().LIZIZ(), fragmentActivityLJJIJIIJI2, this.L, "follower_relation");
                }
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", "personal_homepage");
                eventMapBuilderNewBuilder2.appendParam("enter_method", "click_fans_count");
                if (LJJJLL()) {
                    eventMapBuilderNewBuilder2.appendParam("show_cnt", FollowerNoticeHelper.LIZIZ());
                }
                boolean z = FollowerNoticeHelper.LIZ;
                if (curUser != null) {
                    string = Integer.valueOf(curUser.getFollowerCount()).toString();
                }
                eventMapBuilderNewBuilder2.appendParam("to_fans_num", string);
                eventMapBuilderNewBuilder2.appendParam("tab_name", "fans");
                eventMapBuilderNewBuilder2.appendParam("to_user_id", C16EO.LIZLLL(this.L));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_relation_tab", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "handleFollowerLayout", "()V", "0");
                return;
            }
            return;
        }
        MobClick mobClickObtain2 = MobClick.obtain();
        mobClickObtain2.setEventName("click_fans_count");
        mobClickObtain2.setLabelName("others_homepage");
        MobClickHelper.onEvent(mobClickObtain2);
        EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
        eventMapBuilder2.appendParam("enter_from", "others_homepage");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_fans_count", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "handleFollowerLayout", "()V", "0");
        FragmentActivity fragmentActivityLJJIJIIJI3 = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI3 != null) {
            IFollowRelationService iFollowRelationService2 = C985103mQ.LIZ;
            iFollowRelationService2.LJJI(iFollowRelationService2.LIZ().LIZIZ(), fragmentActivityLJJIJIIJI3, this.L, "follower_relation");
        }
        EventMapBuilder eventMapBuilder3 = new EventMapBuilder();
        eventMapBuilder3.appendParam("enter_from", "others_homepage");
        eventMapBuilder3.appendParam("enter_method", "click_fans_count");
        eventMapBuilder3.appendParam("tab_name", "fans");
        eventMapBuilder3.appendParam("to_user_id", C16EO.LIZLLL(this.L));
        User user6 = this.L;
        if (user6 != null) {
            followStatus = user6.getFollowStatus();
        }
        eventMapBuilder3.appendParam("relation_tag", followStatus);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_relation_tab", eventMapBuilder3.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "handleFollowerLayout", "()V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLLLLL() {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea.LJLLLLLL():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:217:0x059d, code lost:
    
        if (LJLLI() == false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x059f, code lost:
    
        r17.Q.LJFF(java.lang.Boolean.TRUE);
        r17.Q.LJ(r17.D);
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x05ad, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x05ae, code lost:
    
        r17.Q.LJFF(java.lang.Boolean.FALSE);
        LLFZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x05b8, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v5, types: [com.bytedance.dux.text.DuxTextView] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLJ() {
        /*
            Method dump skipped, instructions count: 1465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea.LJJLJ():void");
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.L = user;
        LinearLayout linearLayout = this.s;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LJZL();
    }

    public final ViewTreeObserver LJLIL(ViewTreeObserver viewTreeObserver) {
        if (((Number) OnPreDrawFix.LIZ.getValue()).intValue() != 1) {
            LinearLayout linearLayout = this.s;
            if (linearLayout != null) {
                return linearLayout.getViewTreeObserver();
            }
            return null;
        }
        return viewTreeObserver;
    }

    public final void LJLLJ(long j) {
        String str = this.j;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIJL());
        eventMapBuilderNewBuilder.appendParam(this.i, "like");
        eventMapBuilderNewBuilder.appendParam("total_digg_num", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "mobFavoriteCountShow", "(J)V", "0");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = (PandaEventViewModel.PageVisibleChangedEvent) obj;
        if (pageVisibleChangedEvent != null) {
            if (!pageVisibleChangedEvent.isVisible()) {
                this.G = false;
            }
            if (pageVisibleChangedEvent != null && pageVisibleChangedEvent.isVisible()) {
                if (this.I) {
                    User user = this.L;
                    if (user != null) {
                        LJLLJ(user.getTotalFavorited());
                        this.H = false;
                        return;
                    }
                    return;
                }
                this.H = true;
            }
        }
    }

    public final void LJL(User user) {
        String followerCountStr;
        Intrinsics.checkNotNullParameter(user, "user");
        if (C192241102q.LIZJ(user)) {
            followerCountStr = user.getFansCountStr();
        } else {
            followerCountStr = user.getFollowerCountStr();
        }
        boolean z = true;
        if (LJJZZIII() && followerCountStr != null && followerCountStr.length() != 0) {
            TextView textView = this.w;
            if (textView != null) {
                C10IS.LIZ.getClass();
                textView.setText(C10IS.LIZIZ(followerCountStr));
                return;
            }
            return;
        }
        int iLJIIIZ = C10RI.LJIIIZ(user);
        TextView textView2 = this.w;
        if (textView2 != null) {
            IFansManagerService iFansManagerServiceLJJIFFI = C19471010zp.LIZIZ.LJJIFFI();
            long j = iLJIIIZ;
            String uid = user.getUid();
            if (!LargeFontModeService.LIZ().inFeatureListExperimentGroups() && !C10HS.LIZ()) {
                z = false;
            }
            String displayFansCount = iFansManagerServiceLJJIFFI.getDisplayFansCount(j, uid, z);
            C10IS.LIZ.getClass();
            textView2.setText(C10IS.LIZIZ(displayFansCount));
        }
    }

    public final void LJLI(long j) {
        User user;
        Boolean boolValueOf;
        String totalFavoritedStr = null;
        if (this.P) {
            User user2 = this.L;
            if (user2 != null) {
                boolValueOf = Boolean.valueOf(user2.isBlock());
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                return;
            }
        }
        this.N = String.valueOf(j);
        User user3 = this.L;
        if (user3 != null) {
            totalFavoritedStr = user3.getTotalFavoritedStr();
        }
        if (LJJZZIII() && (user = this.L) != null && user.isHideTotalFavorited()) {
            ViewGroup viewGroup = this.u;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        } else if (LJJZZIII() && totalFavoritedStr != null && totalFavoritedStr.length() != 0) {
            ViewGroup viewGroup2 = this.u;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            this.N = totalFavoritedStr;
            TextView textView = this.x;
            if (textView != null) {
                C10IS.LIZ.getClass();
                textView.setText(C10IS.LIZIZ(totalFavoritedStr));
            }
        } else {
            ViewGroup viewGroup3 = this.u;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            TextView textView2 = this.x;
            if (textView2 != null) {
                C10IS.LIZ.getClass();
                textView2.setText(C10IS.LIZ(j));
            }
        }
        if (this.H) {
            LJLLJ(j);
            this.H = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0156  */
    @Override // X.C10TV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJZ(com.ss.android.ugc.aweme.profile.model.User r13) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea.LJJJZ(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    public final void LJLLL(View view) {
        String strLIZIZ;
        String strRelease;
        String str;
        if (NoDoubleClickUtils.LIZ(view, 500L)) {
            return;
        }
        User user = this.L;
        String str2 = "";
        if (user == null || (strLIZIZ = UserNameUtils.LIZIZ(user, "")) == null) {
            strLIZIZ = "";
        }
        C10IS c10is = C10IS.LIZ;
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        String str3 = this.N;
        if (str3 == null) {
            str3 = "";
        }
        User user2 = this.L;
        c10is.getClass();
        String uid = null;
        if (fragmentActivityLJJIJIIJI != null) {
            DmtDialog.Builder builder = new DmtDialog.Builder(fragmentActivityLJJIJIIJI);
            SmartImageView smartImageView = new SmartImageView(fragmentActivityLJJIJIIJI);
            C19427610sp.LIZJ(smartImageView, "profile", "popup_likes.png");
            builder.setCustomImageView(smartImageView);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str3);
            sb.append("");
            String strRelease2 = StringBuilderCache.release(sb);
            if (TextUtils.isEmpty(strLIZIZ) || TextUtils.isEmpty(strRelease2)) {
                strRelease = "";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('\"');
                sb2.append(strLIZIZ);
                sb2.append('\"');
                sb2.append(fragmentActivityLJJIJIIJI.getResources().getString(R.string.__res_0x7f1131d0));
                sb2.append(strRelease2);
                sb2.append(fragmentActivityLJJIJIIJI.getResources().getString(R.string.__res_0x7f1131d1));
                strRelease = StringBuilderCache.release(sb2);
            }
            builder.setMessage(strRelease);
            builder.setPositiveButton(R.string.__res_0x7f1138d4, (DialogInterface.OnClickListener) null);
            builder.setLandscape(PadCommonServiceImpl.LIZJ().LIZIZ());
            builder.create().showDmtDialog();
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("click_like_count");
            if (C10W6.LJIL(user2)) {
                str = "personal_homepage";
            } else {
                str = "others_homepage";
            }
            mobClickObtain.setLabelName(str);
            MobClickHelper.onEvent(mobClickObtain);
        }
        String str4 = this.h;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIJL());
        eventMapBuilderNewBuilder.appendParam(this.i, "like");
        if (LJJJLIIL()) {
            str2 = "profile_page";
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", str2);
        User user3 = this.L;
        if (user3 != null) {
            uid = user3.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str4, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "onDragClick", "(Landroid/view/View;)V", "0");
    }

    public final void LLIIII(int i) {
        int i2;
        int measuredWidth;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        int measuredWidth2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        int measuredWidth3 = 0;
        if (this.F.LIZLLL()) {
            LinearLayout linearLayout = this.s;
            if (linearLayout != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._3_5_res_0x7f0ac45d)) != null) {
                LayoutParamExtensionsKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, i);
            }
            LinearLayout linearLayout2 = this.s;
            if (linearLayout2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id._3_8_res_0x7f0ac460)) != null) {
                LayoutParamExtensionsKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, i);
            }
            LinearLayout linearLayout3 = this.s;
            if (linearLayout3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id._3___res_0x7f0ac464)) != null) {
                LayoutParamExtensionsKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, i);
            }
            LinearLayout linearLayout4 = this.s;
            if (linearLayout4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout4, R.id._3_y_res_0x7f0ac456)) != null) {
                LayoutParamExtensionsKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, 0);
            }
            int i3 = this.U;
            if (i3 == R.id._3_y_res_0x7f0ac456) {
                LinearLayout linearLayout5 = this.s;
                if (linearLayout5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout5, R.id._3_y_res_0x7f0ac456)) != null) {
                    measuredWidth2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getMeasuredWidth();
                } else {
                    measuredWidth2 = 0;
                }
                LinearLayout linearLayout6 = this.s;
                if (linearLayout6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout6, R.id._3_z_res_0x7f0ac457)) != null) {
                    measuredWidth3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getMeasuredWidth();
                }
                this.f11812Y = (measuredWidth2 - measuredWidth3) / 2;
                LinearLayout linearLayout7 = this.s;
                if (linearLayout7 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout7, R.id.je6)) != null) {
                    LayoutParamExtensionsKt.LJI(-this.f11812Y, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                }
                DuxBadgeView duxBadgeView = this.f11811X;
                if (duxBadgeView != null) {
                    LayoutParamExtensionsKt.LJI(-this.f11812Y, duxBadgeView);
                    return;
                }
                return;
            }
            if (i3 == -1) {
                return;
            }
            try {
                LinearLayout linearLayout8 = this.s;
                if (linearLayout8 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout8, i3)) != null) {
                    measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getMeasuredWidth();
                } else {
                    measuredWidth = 0;
                }
                LinearLayout linearLayout9 = this.s;
                if (linearLayout9 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout9, this.V)) != null) {
                    measuredWidth3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredWidth();
                }
                this.f11812Y = (measuredWidth - measuredWidth3) / 2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.pan20", "updateFollowerNoticeView", "java/lang/Throwable", ProfileManager.VERSION);
            }
            LJLLILLLL();
            return;
        }
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(this.u, this.z, this.A);
        if (LJLJI(this.L, false)) {
            if (this.F.LIZJ()) {
                listMutableListOf.add(this.C);
            } else {
                listMutableListOf.add(1, this.C);
            }
        }
        int size = listMutableListOf.size();
        int i4 = 0;
        for (Object obj : CollectionsKt___CollectionsKt.filterNotNull(listMutableListOf)) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj;
            if (i4 == size - 1) {
                i2 = 0;
            } else {
                i2 = i;
            }
            LayoutParamExtensionsKt.LJ(view, i2);
            i4 = i5;
        }
    }

    public final boolean LJLJI(User user, boolean z) {
        if (!LJJJLIIL()) {
            return false;
        }
        if (this.F.LIZLLL() && !z) {
            return this.F.LIZIZ();
        }
        if (user == null || C10W6.LJJI(user) || C10W6.LJJIFFI(user) || !C19391710n2.LIZIZ.LJIILLIIL().LIZLLL(user)) {
            return false;
        }
        return true;
    }

    public final void LLII(float f, float f2) {
        for (TextView textView : this.g) {
            if (textView != null) {
                textView.setTextSize(1, f);
            }
        }
        DuxTextView duxTextView = this.W;
        if (duxTextView != null) {
            duxTextView.setTextSize(1, f - 6.0f);
        }
        for (TextView textView2 : this.f) {
            if (textView2 != null) {
                textView2.setTextSize(1, f2);
            }
        }
        for (TextView textView3 : this.g) {
            if (textView3 != null) {
                UIExtKt.LJ(textView3);
            }
        }
        for (TextView textView4 : this.f) {
            if (textView4 != null) {
                UIExtKt.LJ(textView4);
            }
        }
    }

    public final void LJZ(View view, boolean z) {
        String uid;
        int newFriendCount;
        String uid2;
        String str;
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI != null) {
            IFollowRelationService iFollowRelationService = C985103mQ.LIZ;
            User user = this.L;
            if (z) {
                str = "double_follow_friend_relation";
            } else {
                str = "familiar_friend_relation";
            }
            iFollowRelationService.LJJI(iFollowRelationService.LIZ().LIZIZ(), fragmentActivityLJJIJIIJI, user, str);
        }
        String str2 = this.l;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        String str3 = this.f11813m;
        User user2 = this.L;
        String str4 = "";
        if (user2 == null || (uid = user2.getUid()) == null) {
            uid = "";
        }
        eventMapBuilder.appendParam(str3, uid);
        eventMapBuilder.appendParam(this.n, this.q);
        String str5 = this.o;
        User user3 = this.L;
        if (user3 != null) {
            newFriendCount = user3.getNewFriendCount();
        } else {
            newFriendCount = 0;
        }
        eventMapBuilder.appendParam(str5, newFriendCount);
        eventMapBuilder.appendParam(this.p, this.r);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "onFriendClick", "(Landroid/view/View;Z)V", "0");
        String str6 = this.h;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIJL());
        eventMapBuilderNewBuilder.appendParam(this.i, "friend");
        if (LJJJLIIL()) {
            str4 = "profile_page";
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", str4);
        User user4 = this.L;
        if (user4 != null) {
            uid2 = user4.getUid();
        } else {
            uid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str6, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "onFriendClick", "(Landroid/view/View;Z)V", "0");
    }

    public final void LJJLJLI(int i, int i2) {
        float fLJIIIZ;
        float fLJIIIZ2;
        int measuredWidth;
        int i3;
        int measuredWidth2;
        int measuredWidth3;
        if (i2 == 0) {
            return;
        }
        if (ProfileLargeFontRefineExp.LIZ()) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            fLJIIIZ = ProfileLargeFontModeUtil.LJIIIZ(18, 2, 3);
        } else {
            fLJIIIZ = 18.0f;
        }
        if (ProfileLargeFontRefineExp.LIZ()) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            fLJIIIZ2 = ProfileLargeFontModeUtil.LJIIIZ(14, 1, 2);
        } else {
            fLJIIIZ2 = 14.0f;
        }
        LLII(fLJIIIZ, fLJIIIZ2);
        int i4 = 0;
        for (View view : this.e) {
            UIExtKt.LJ(view);
            if (view != null) {
                measuredWidth3 = view.getMeasuredWidth();
            } else {
                measuredWidth3 = 0;
            }
            i4 += measuredWidth3;
        }
        DuxTextView duxTextView = this.W;
        if (duxTextView == null) {
            measuredWidth = 0;
        } else {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            duxTextView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            measuredWidth = duxTextView.getMeasuredWidth();
        }
        int i5 = i - i4;
        double d = (i5 * 1.0d) / i2;
        float f = 12;
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost((int) d, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        LLIIII(iCoerceAtLeast);
        if (this.U == R.id._3_y_res_0x7f0ac456 && (i5 - (iCoerceAtLeast * i2)) + this.f11812Y <= measuredWidth && LLD()) {
            DuxTextView duxTextView2 = this.W;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(8);
            }
            DuxBadgeView duxBadgeView = this.f11811X;
            if (duxBadgeView != null) {
                duxBadgeView.setVisibility(0);
            }
        }
        if (d < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            int iRoundToInt = i - (i2 * MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            int i6 = 18;
            int i7 = 12;
            do {
                int i8 = (i7 + i6) / 2;
                for (TextView textView : this.g) {
                    if (textView != null) {
                        textView.setTextSize(1, i8);
                        UIExtKt.LJ(textView);
                    }
                }
                int i9 = 0;
                for (View view2 : this.e) {
                    if (view2 != null) {
                        UIExtKt.LJ(view2);
                        measuredWidth2 = view2.getMeasuredWidth();
                    } else {
                        measuredWidth2 = 0;
                    }
                    i9 += measuredWidth2;
                }
                if (iRoundToInt >= i9) {
                    i3 = i7;
                    i7 = i8 + 1;
                } else {
                    i3 = i8 - 1;
                    i6 = i3;
                }
            } while (i7 <= i6);
            for (TextView textView2 : this.g) {
                if (textView2 != null) {
                    textView2.setTextSize(1, i3);
                    UIExtKt.LJ(textView2);
                }
            }
        }
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        boolean z;
        int i;
        int iDp2px;
        ViewGroup viewGroup2;
        TextView textView;
        TextView textView2;
        String string;
        ViewGroup viewGroup3;
        TextView textView3;
        TextView textView4;
        String string2;
        ViewGroup viewGroup4;
        TextView textView5;
        TextView textView6;
        String string3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup instanceof LinearLayout) {
            if (LJJJLIIL()) {
                z = true;
            } else {
                z = false;
            }
            this.f11810O = z;
            if (z) {
                i = R.layout.__res_0x7f0d2b95;
            } else {
                i = R.layout.__res_0x7f0d2b94;
            }
            LinearLayout linearLayout = (LinearLayout) viewGroup;
            View viewLJII = PandaViewUtils.LJII(activity, i, LJJJLIIL());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.leftMargin = DuxUnitExtensionKt.dp2px(16);
            if (!C00EB.LIZ && !this.f11810O) {
                iDp2px = DuxUnitExtensionKt.dp2px(16);
            } else {
                iDp2px = 0;
            }
            layoutParams.rightMargin = iDp2px;
            linearLayout.addView(viewLJII, layoutParams);
            this.s = linearLayout;
            ViewGroup viewGroup5 = null;
            if (LJJJLIIL()) {
                LJJLJ();
            } else {
                LinearLayout linearLayout2 = this.s;
                if (linearLayout2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id._3_y_res_0x7f0ac456)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                LinearLayout linearLayout3 = this.s;
                if (linearLayout3 != null) {
                    viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id._3_5_res_0x7f0ac45d);
                } else {
                    viewGroup2 = null;
                }
                this.u = viewGroup2;
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS40S0100000_2(this, 3494));
                }
                LinearLayout linearLayout4 = this.s;
                if (linearLayout4 != null) {
                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout4, R.id._3_6_res_0x7f0ac45e);
                } else {
                    textView = null;
                }
                this.x = textView;
                LinearLayout linearLayout5 = this.s;
                if (linearLayout5 != null) {
                    textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout5, R.id._3_7_res_0x7f0ac45f);
                } else {
                    textView2 = null;
                }
                this.y = textView2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.K);
                FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
                String str = "";
                if (fragmentActivityLJJIJIIJI == null || (string = fragmentActivityLJJIJIIJI.getString(R.string.__res_0x7f1131d3)) == null) {
                    string = "";
                }
                sb.append(string);
                String strRelease = StringBuilderCache.release(sb);
                TextView textView7 = this.y;
                if (textView7 != null) {
                    textView7.setText(strRelease);
                }
                LinearLayout linearLayout6 = this.s;
                if (linearLayout6 != null) {
                    viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout6, R.id._3_8_res_0x7f0ac460);
                } else {
                    viewGroup3 = null;
                }
                this.z = viewGroup3;
                LinearLayout linearLayout7 = this.s;
                if (linearLayout7 != null) {
                    textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout7, R.id._3___res_0x7f0ac463);
                } else {
                    textView3 = null;
                }
                this.f11809J = textView3;
                LinearLayout linearLayout8 = this.s;
                if (linearLayout8 != null) {
                    textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout8, R.id._3_9_res_0x7f0ac461);
                } else {
                    textView4 = null;
                }
                this.v = textView4;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.K);
                FragmentActivity fragmentActivityLJJIJIIJI2 = LJJIJIIJI();
                if (fragmentActivityLJJIJIIJI2 == null || (string2 = fragmentActivityLJJIJIIJI2.getString(R.string.__res_0x7f1132b1)) == null) {
                    string2 = "";
                }
                sb2.append(string2);
                String strRelease2 = StringBuilderCache.release(sb2);
                TextView textView8 = this.f11809J;
                if (textView8 != null) {
                    textView8.setText(strRelease2);
                }
                ViewGroup viewGroup6 = this.z;
                if (viewGroup6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup6, new ACListenerS40S0100000_2(this, 3497));
                }
                LinearLayout linearLayout9 = this.s;
                if (linearLayout9 != null) {
                    viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout9, R.id._3___res_0x7f0ac464);
                } else {
                    viewGroup4 = null;
                }
                this.A = viewGroup4;
                if (viewGroup4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup4, new ACListenerS40S0100000_2(this, 3498));
                }
                LinearLayout linearLayout10 = this.s;
                if (linearLayout10 != null) {
                    textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout10, R.id._3___res_0x7f0ac465);
                } else {
                    textView5 = null;
                }
                this.w = textView5;
                LinearLayout linearLayout11 = this.s;
                if (linearLayout11 != null) {
                    textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout11, R.id._3_b_res_0x7f0ac467);
                } else {
                    textView6 = null;
                }
                this.B = textView6;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.K);
                FragmentActivity fragmentActivityLJJIJIIJI3 = LJJIJIIJI();
                if (fragmentActivityLJJIJIIJI3 != null && (string3 = fragmentActivityLJJIJIIJI3.getString(R.string.__res_0x7f1132a4)) != null) {
                    str = string3;
                }
                sb3.append(str);
                String strRelease3 = StringBuilderCache.release(sb3);
                TextView textView9 = this.B;
                if (textView9 != null) {
                    textView9.setText(strRelease3);
                }
            }
            LJLJL();
            BasePandaFragment basePandaFragmentLJJJIL = LJJJIL();
            if (basePandaFragmentLJJJIL != null) {
                VisitorViewModel.Companion.getClass();
                VisitorViewModel visitorViewModelLIZ = VisitorViewModel.Companion.LIZ(basePandaFragmentLJJJIL);
                if (visitorViewModelLIZ != null && (mutableLiveDataYk1 = visitorViewModelLIZ.Yk1()) != null) {
                    mutableLiveDataYk1.observe(basePandaFragmentLJJJIL, new AObjectS175S0100000_38(this, 157));
                }
            }
            LinearLayout linearLayout12 = this.s;
            if (linearLayout12 != null) {
                viewGroup5 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout12, R.id._3_1_res_0x7f0ac459);
            }
            this.f11814t = viewGroup5;
            LL();
            View[] viewArr = this.e;
            int length = viewArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                View view = viewArr[i2];
                int i4 = i3 + 1;
                if (i3 != this.e.length - 1) {
                    C1214150hak.LJII(view, PandaViewUtils.LJIIL(16.0f));
                }
                if (ProfileHeaderSpaceUIOptExp.LIZ() && this.f11810O && view != null) {
                    C1072340du1.LIZ(view, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                i2++;
                i3 = i4;
            }
            if (this.f11810O) {
                ViewGroup viewGroup7 = this.f11814t;
                if (viewGroup7 != null) {
                    viewGroup7.setPadding(0, 0, 0, 0);
                }
                ViewGroup viewGroup8 = this.f11814t;
                if (viewGroup8 != null) {
                    LayoutParamExtensionsKt.setLayoutWidth(viewGroup8, -1);
                }
            } else if (ProfileHeaderSpaceUIOptExp.LIZ()) {
                ViewGroup viewGroup9 = this.f11814t;
                if (viewGroup9 != null) {
                    C1214150hak.LJIIIIZZ(viewGroup9, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                ViewGroup viewGroup10 = this.f11814t;
                if (viewGroup10 != null) {
                    C1214150hak.LJFF(viewGroup10, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                ViewGroup viewGroup11 = this.f11814t;
                if (viewGroup11 != null) {
                    float f = 0;
                    viewGroup11.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            } else {
                ViewGroup viewGroup12 = this.f11814t;
                if (viewGroup12 != null) {
                    float f2 = 16;
                    viewGroup12.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            }
            LJJLIIJ(this);
            LJJLIL(new AObjectS175S0100000_38(this, 158));
            LJJLIIIJJI(new AObjectS175S0100000_38(this, 159));
            if (!LJJJLIIL()) {
                LJZL();
            }
            final CoroutineScope coroutineScope = this.R;
            BasePandaFragment basePandaFragmentLJJJIL2 = LJJJIL();
            Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
            if (basePandaFragmentLJJJIL2 != null) {
                basePandaFragmentLJJJIL2.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0FWa
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                    }
                });
            }
            if (FollowerNoticeHelper.LIZLLL() && LJJJLL()) {
                C0M1D.LIZ(activity).x7(new InterfaceC2209471BSs() { // from class: X.10YU
                    public final void LIZ(String str2, String str3, boolean z2, boolean z3) {
                        if (str2 != null && str3 != null) {
                            boolean z4 = FollowerNoticeHelper.LIZ;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("onTabChanged toFragmentTag ");
                            sb4.append(str2);
                            sb4.append(" lastFragmentTag ");
                            sb4.append(str3);
                            ALog.i("FollowerNotice", StringBuilderCache.release(sb4));
                            if (Intrinsics.areEqual(str3, "USER")) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("onTabLeaveFromProfile isNoticeShowing ");
                                sb5.append(FollowerNoticeHelper.LIZIZ);
                                ALog.i("FollowerNotice", StringBuilderCache.release(sb5));
                                if (FollowerNoticeHelper.LIZIZ) {
                                    ALog.i("FollowerNotice", "onTabLeaveFromProfile isNoticeShowing trigger+1");
                                    FollowerNoticeBeats followerNoticeBeats = FollowerNoticeBeats.LJ;
                                    followerNoticeBeats.getClass();
                                    ((C1D5L) FollowerNoticeBeats.LJFF.getValue()).trigger();
                                    if (!followerNoticeBeats.LIZIZ()) {
                                        FollowerNoticeHelper.LJ("personal_homepage", "personal_homepage");
                                    }
                                }
                            }
                            if (Intrinsics.areEqual(str2, "USER")) {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("onTabChangeToProfile isNoticeShowing ");
                                sb6.append(FollowerNoticeHelper.LIZIZ);
                                ALog.i("FollowerNotice", StringBuilderCache.release(sb6));
                                if (FollowerNoticeHelper.LIZIZ) {
                                    FollowerNoticeHelper.LJFF(AccountProxyService.userService().getCurUser());
                                }
                            }
                        }
                    }

                    @Override // X.InterfaceC2209471BSs
                    public final void LJJLJLI(String str2, String str3, boolean z2, boolean z3, Bundle bundle) {
                        LIZ(str2, str3, z2, z3);
                    }
                });
                Disposable disposableSubscribe = AnonymousClass1164.LIZIZ.LJFF().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 700), 114), new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(491), 114));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                this.H0.add(disposableSubscribe);
            }
            return this.s;
        }
        "rootView is Illegal".toString();
        throw new IllegalArgumentException("rootView is Illegal");
    }

    public static void LLFII(FragmentActivity fragmentActivity, Integer num, boolean z) {
        String strReplace$default;
        if (num != null && num.intValue() != 0) {
            try {
                strReplace$default = fragmentActivity.getResources().getText(num.intValue()).toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.pan20", "resToText", "java/lang/Exception", ProfileManager.VERSION);
                strReplace$default = "";
            }
            if (z) {
                strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, "粉丝列表", "粉丝页面", false, 4, (Object) null);
            }
            DuxToast.showText(fragmentActivity, strReplace$default);
        }
    }

    public final void LLIFFJFJJ(int i, String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateHomepageCount ");
        sb.append(i);
        sb.append(", mutual:");
        sb.append(z);
        sb.append(", reason:");
        sb.append(str);
        RelationLog.i("friend_count", StringBuilderCache.release(sb));
        TextView textView = this.E;
        if (textView != null) {
            C10IS.LIZ.getClass();
            textView.setText(C10IS.LIZ(i));
        }
    }

    public final void LJZI(int i, User user, boolean z) {
        if (user != null && !this.G) {
            String str = this.k;
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam(this.f11813m, user.getUid());
            eventMapBuilder.appendParam(this.n, this.q);
            eventMapBuilder.appendParam(this.o, i);
            eventMapBuilder.appendParam(this.p, this.r);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "reportFriendsEntranceShow", "(Lcom/ss/android/ugc/aweme/profile/model/User;IZ)V", "0");
            if (z) {
                EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
                eventMapBuilder2.appendParam(this.n, this.q);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_list_entrance_show", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea", "reportFriendsEntranceShow", "(Lcom/ss/android/ugc/aweme/profile/model/User;IZ)V", "0");
            }
            this.G = true;
        }
    }

    public final boolean LLI(float f, float f2, int i, int i2) {
        int measuredWidth;
        int measuredWidth2;
        if (i2 == 0) {
            return false;
        }
        LLII(f, f2);
        int i3 = 0;
        for (View view : this.e) {
            if (C00D2.LIZ) {
                if (view != null) {
                    if (view.getVisibility() == 8) {
                    }
                    UIExtKt.LJ(view);
                    measuredWidth2 = view.getMeasuredWidth();
                }
                measuredWidth2 = 0;
            } else if (view != null) {
                UIExtKt.LJ(view);
                measuredWidth2 = view.getMeasuredWidth();
            } else {
                measuredWidth2 = 0;
            }
            i3 += measuredWidth2;
        }
        DuxTextView duxTextView = this.W;
        if (duxTextView == null) {
            measuredWidth = 0;
        } else {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            duxTextView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            measuredWidth = duxTextView.getMeasuredWidth();
        }
        int i4 = i - i3;
        double d = i2;
        double d2 = ((i4 - (measuredWidth / 2)) * 1.0d) / d;
        if (d2 < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            return false;
        }
        if (this.U == R.id._3_y_res_0x7f0ac456 && (i4 - (d * d2)) + this.f11812Y <= measuredWidth && LLD()) {
            DuxTextView duxTextView2 = this.W;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(8);
            }
            DuxBadgeView duxBadgeView = this.f11811X;
            if (duxBadgeView != null) {
                duxBadgeView.setVisibility(0);
            }
        }
        LLIIII(RangesKt___RangesKt.coerceAtMost((int) d2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        return true;
    }
}
