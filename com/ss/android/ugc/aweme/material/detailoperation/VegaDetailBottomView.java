package com.ss.android.ugc.aweme.material.detailoperation;

import X.AbstractC550300LbN;
import X.C0XNL;
import X.C1318760kJT;
import X.C1325650kUa;
import X.C554260Lhl;
import X.InterfaceC550250LbI;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.material.IGeneralVegaService;
import com.ss.android.ugc.aweme.material.VideoCutDownloadStatusChangeEvent;
import com.ss.android.ugc.aweme.material.service.GeneralVegaServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class VegaDetailBottomView extends AbstractC550300LbN implements View.OnClickListener {
    public FrameLayout A;
    public ImageView B;
    public DmtTextView C;
    public String D;
    public boolean E;
    public String F;
    public final CoroutineScope q;
    public RelativeLayout r;
    public DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public DmtTextView f11186t;
    public DmtTextView u;
    public FrameLayout v;
    public ImageView w;
    public ImageView x;
    public DmtTextView y;
    public FrameLayout z;

    @Override // X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
        EventBusWrapper.unregister(this);
        CoroutineScopeKt.cancel$default(this.q, null, 1, null);
    }

    public static IGeneralVegaService LJJIIZI() {
        IGeneralVegaService iGeneralVegaServiceLJIILIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGeneralVegaService.class, false);
        if (serviceFromMap != null) {
            iGeneralVegaServiceLJIILIIL = (IGeneralVegaService) serviceFromMap;
        } else {
            iGeneralVegaServiceLJIILIIL = GeneralVegaServiceImpl.LJIILIIL();
        }
        Intrinsics.checkNotNullExpressionValue(iGeneralVegaServiceLJIILIIL, "getService(...)");
        return iGeneralVegaServiceLJIILIIL;
    }

    public final boolean LJJII() {
        Context context;
        Fragment fragment = this.i.getFragment();
        if (fragment != null && (context = fragment.getContext()) != null) {
            return LJJIIZI().LJIIL(context, this.D);
        }
        return true;
    }

    public final void LJJIJIIJI() {
        FrameLayout frameLayout = this.z;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        LJJIIZI().LIZIZ();
    }

    public final void LJJIJIL() {
        boolean zLJJII = LJJII();
        if (zLJJII) {
            LJJIL(zLJJII);
        } else {
            BuildersKt__Builders_commonKt.launch$default(this.q, null, null, new VegaDetailBottomView$resetButtonToIdle$1(this, zLJJII, null), 3, null);
        }
    }

    public final void LJJIJLIJ() {
        if (LJJIIZI().LJIIJ()) {
            FrameLayout frameLayout = this.z;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            FrameLayout frameLayout2 = this.z;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS50S0100000_13(this, 215));
            }
        }
    }

    @Override // X.AbstractC550300LbN
    public final void onShow() {
        String enterFrom;
        IGeneralVegaService iGeneralVegaServiceLJJIIZI = LJJIIZI();
        FeedParam feedParam = this.o;
        if (feedParam != null) {
            enterFrom = feedParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        String strLJIIIZ = iGeneralVegaServiceLJJIIZI.LJIIIZ(enterFrom);
        if (strLJIIIZ == null) {
            return;
        }
        this.D = strLJIIIZ;
        if (LJJII() || !this.E) {
            LJJIJIL();
        }
    }

    public final Integer LJJIIJZLJL() {
        String str = this.D;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -731943687) {
                if (iHashCode != 3836) {
                    if (iHashCode == 1333268606 && str.equals("video_cut")) {
                        return Integer.valueOf(R.drawable.__res_0x7f08176a);
                    }
                    return null;
                }
                if (str.equals("xt")) {
                    return Integer.valueOf(R.drawable.__res_0x7f081764);
                }
                return null;
            }
            if (str.equals("dreamina")) {
                return Integer.valueOf(R.drawable.__res_0x7f081763);
            }
            return null;
        }
        return null;
    }

    public final void LJJIJL(int i) {
        ImageView imageView = this.w;
        Drawable drawable = null;
        if (imageView != null) {
            drawable = imageView.getDrawable();
        }
        if ((drawable instanceof ClipDrawable) && drawable != null) {
            drawable.setLevel(i * 100);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJIII(this, view);
        } else {
            OperateMonitor.onClick(view, VegaDetailBottomView.class.getName());
            LJJIII(this, view);
        }
    }

    public final String LJJIJ(String str) {
        String serverInnerJumpParams;
        Object objCreateFailure;
        FeedParam feedParam = this.o;
        Object obj = null;
        if (feedParam != null) {
            serverInnerJumpParams = feedParam.getServerInnerJumpParams();
        } else {
            serverInnerJumpParams = null;
        }
        if (serverInnerJumpParams == null) {
            return null;
        }
        try {
            objCreateFailure = new JSONObject(serverInnerJumpParams).optString(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.det7.VegaDetailBottomView", "getParamFromJSBExtra", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    @Override // X.AbstractC550510Lbi
    public final void LJFF(VideoItemParams videoItemParams) {
        String enterFrom;
        Context context;
        String str;
        LJI(videoItemParams);
        IGeneralVegaService iGeneralVegaServiceLJJIIZI = LJJIIZI();
        FeedParam feedParam = this.o;
        if (feedParam != null) {
            enterFrom = feedParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        String strLJIIIZ = iGeneralVegaServiceLJJIIZI.LJIIIZ(enterFrom);
        if (strLJIIIZ == null) {
            return;
        }
        this.D = strLJIIIZ;
        IGeneralVegaService iGeneralVegaServiceLJJIIZI2 = LJJIIZI();
        Fragment fragment = this.i.getFragment();
        if (fragment != null && (context = fragment.getContext()) != null) {
            iGeneralVegaServiceLJJIIZI2.LJIIJJI(context, this.D);
            if (LJJII()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            LJJIJIIJIL("anchor_inflow_guide_btn_show", str, null);
            FrameLayout frameLayout = this.A;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS50S0100000_13(this, 213));
            }
            FrameLayout frameLayout2 = this.v;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS50S0100000_13(this, 214));
            }
        }
    }

    public final void LJJIL(boolean z) {
        RelativeLayout relativeLayout = this.r;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        FrameLayout frameLayout = this.A;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        Integer numLJJIIJZLJL = LJJIIJZLJL();
        if (numLJJIIJZLJL != null) {
            int iIntValue = numLJJIIJZLJL.intValue();
            ImageView imageView = this.B;
            if (imageView != null) {
                imageView.setImageResource(iIntValue);
            }
            ImageView imageView2 = this.B;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
        } else {
            new ALambdaS844S0100000_13(this, 604);
        }
        Integer numLJJIIZ = LJJIIZ(false, z);
        if (numLJJIIZ != null) {
            int iIntValue2 = numLJJIIZ.intValue();
            DmtTextView dmtTextView = this.C;
            if (dmtTextView != null) {
                dmtTextView.setText(iIntValue2);
            }
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        if (view == null) {
            return;
        }
        EventBusWrapper.register(this);
        float currentFontScale = LargeFontModeService.LIZ().getCurrentFontScale();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        this.r = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.obe);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.evf);
        if (dmtTextView != null) {
            this.s = dmtTextView;
            dmtTextView.setTextSize(1, UIUtils.px2dip(view.getContext(), dmtTextView.getTextSize() / currentFontScale) * 1.0f);
        }
        DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.evg);
        if (dmtTextView2 != null) {
            this.f11186t = dmtTextView2;
            dmtTextView2.setTextSize(1, UIUtils.px2dip(view.getContext(), dmtTextView2.getTextSize() / currentFontScale) * 1.0f);
        }
        DmtTextView dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.evh);
        if (dmtTextView3 != null) {
            this.u = dmtTextView3;
            dmtTextView3.setTextSize(1, UIUtils.px2dip(view.getContext(), dmtTextView3.getTextSize() / currentFontScale) * 1.0f);
        }
        this.v = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.obc);
        this.w = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mwb);
        this.x = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mwc);
        this.y = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._167_res_0x7f0ab6f6);
        this.z = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_r_res_0x7f0a5fb7);
        RelativeLayout relativeLayout = this.r;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        this.A = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ocx);
        this.B = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m35);
        this.C = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2cr_res_0x7f0ab878);
        FrameLayout frameLayout = this.A;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVegaDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent event) throws Resources.NotFoundException {
        Context context;
        Intrinsics.checkNotNullParameter(event, "event");
        Fragment fragment = this.i.getFragment();
        if (fragment != null && (context = fragment.getContext()) != null) {
            Set<String> set = C554260Lhl.LIZ;
            C554260Lhl.LIZ(this.D);
            String string = null;
            switch (C1325650kUa.LIZ[event.LIZ.ordinal()]) {
                case 1:
                    break;
                case 2:
                    ImageView imageView = this.x;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    LJJIJL(event.LIZJ);
                    DmtTextView dmtTextView = this.y;
                    if (dmtTextView != null) {
                        Resources resources = context.getResources();
                        if (resources != null) {
                            string = resources.getString(R.string.__res_0x7f112458, Integer.valueOf(event.LIZJ));
                        }
                        dmtTextView.setText(string);
                    }
                    LJJIJLIJ();
                    LJJIIZI().LIZIZ();
                    this.E = true;
                    break;
                case 3:
                    ImageView imageView2 = this.x;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                    LJJIJL(event.LIZJ);
                    DmtTextView dmtTextView2 = this.y;
                    if (dmtTextView2 != null) {
                        Resources resources2 = context.getResources();
                        if (resources2 != null) {
                            string = resources2.getString(R.string.__res_0x7f112456);
                        }
                        dmtTextView2.setText(string);
                    }
                    LJJIJLIJ();
                    this.E = true;
                    break;
                case 4:
                    LJJIJIL();
                    LJJIJIIJI();
                    this.E = false;
                    break;
                case 5:
                    LJJIJL(100);
                    LJJIJIL();
                    LJJIJIIJI();
                    this.E = false;
                    break;
                case 6:
                    LJJIJL(100);
                    LJJIJIL();
                    LJJIJIIJI();
                    this.E = false;
                    break;
                default:
                    LJJIJL(100);
                    LJJIJIL();
                    LJJIJIIJI();
                    this.E = false;
                    break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIIJ(kotlin.coroutines.Continuation<? super java.lang.Boolean> r20) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.material.detailoperation.VegaDetailBottomView.LJJIIJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VegaDetailBottomView(View view, InterfaceC550250LbI managerContext) {
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        this.q = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null)));
    }

    public static String LJJIFFI(String str, String str2) {
        if (str != null && !StringsKt__StringsKt.isBlank(str) && !StringsKt__StringsKt.isBlank("inflow_item_id") && str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            return Uri.parse(str).buildUpon().appendQueryParameter("inflow_item_id", str2).build().toString();
        }
        return str;
    }

    public static void LJJIII(VegaDetailBottomView vegaDetailBottomView, View view) {
        String simpleName;
        vegaDetailBottomView.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(vegaDetailBottomView.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat.det7.VegaDetailBottomView", "com_ss_android_ugc_aweme_material_detailoperation_VegaDetailBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final Integer LJJIIZ(boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        Integer numValueOf = Integer.valueOf(R.string.__res_0x7f11b505);
        if (z) {
            String str = this.D;
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -731943687) {
                    if (iHashCode != 3836) {
                        if (iHashCode == 1333268606 && str.equals("video_cut")) {
                            return Integer.valueOf(R.string.__res_0x7f1123e7);
                        }
                        return numValueOf;
                    }
                    if (!str.equals("xt")) {
                        return numValueOf;
                    }
                    return Integer.valueOf(R.string.__res_0x7f1123e3);
                }
                if (!str.equals("dreamina")) {
                    return numValueOf;
                }
                return Integer.valueOf(R.string.__res_0x7f1123e2);
            }
            return numValueOf;
        }
        String str2 = this.D;
        if (str2 != null) {
            int iHashCode2 = str2.hashCode();
            if (iHashCode2 != -731943687) {
                if (iHashCode2 != 3836) {
                    if (iHashCode2 == 1333268606 && str2.equals("video_cut")) {
                        if (z2) {
                            i3 = R.string.__res_0x7f1123f3;
                        } else {
                            i3 = R.string.__res_0x7f1123f0;
                        }
                        return Integer.valueOf(i3);
                    }
                    return numValueOf;
                }
                if (!str2.equals("xt")) {
                    return numValueOf;
                }
                if (z2) {
                    i2 = R.string.__res_0x7f1123f4;
                } else {
                    i2 = R.string.__res_0x7f1123f1;
                }
                return Integer.valueOf(i2);
            }
            if (!str2.equals("dreamina")) {
                return numValueOf;
            }
            if (z2) {
                i = R.string.__res_0x7f1123f2;
            } else {
                i = R.string.__res_0x7f1123ef;
            }
            return Integer.valueOf(i);
        }
        return numValueOf;
    }

    public final void LJJIJIIJIL(String str, String str2, String str3) {
        String aid;
        String authorUid;
        String launchEventType;
        Object objCreateFailure;
        String strOptString;
        Object objCreateFailure2;
        String str4;
        String str5 = "";
        Aweme aweme = this.a;
        String strOptString2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = this.a;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        FeedParam feedParam = this.o;
        if (feedParam != null) {
            launchEventType = feedParam.getLaunchEventType();
        } else {
            launchEventType = null;
        }
        String strLJJIJ = LJJIJ("log_extra");
        try {
            if (strLJJIJ == null) {
                str4 = "";
            } else {
                str4 = strLJJIJ;
            }
            objCreateFailure = new JSONObject(str4);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.det7.VegaDetailBottomView", "reportAnchorInflowGuideBtnEvent", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("image_anchor_extra");
        } else {
            strOptString = null;
        }
        try {
            if (strOptString == null) {
                strOptString = "";
            }
            objCreateFailure2 = new JSONObject(strOptString);
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mat.det7.VegaDetailBottomView", "reportAnchorInflowGuideBtnEvent", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            objCreateFailure2 = null;
        }
        JSONObject jSONObject2 = (JSONObject) objCreateFailure2;
        if (jSONObject2 != null) {
            strOptString2 = jSONObject2.optString("app_name");
        }
        IGeneralVegaService iGeneralVegaServiceLJJIIZI = LJJIIZI();
        if (launchEventType != null) {
            str5 = launchEventType;
        }
        iGeneralVegaServiceLJJIIZI.LIZLLL(str, null, null, aid, authorUid, str5, null, strOptString2, null, null, null, null, strLJJIJ, str2, str3);
    }
}
