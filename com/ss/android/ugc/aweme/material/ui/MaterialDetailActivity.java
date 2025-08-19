package com.ss.android.ugc.aweme.material.ui;

import X.AbstractC1325470kUI;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1311904y2;
import X.C1324690kT2;
import X.C1324710kT4;
import X.C1324760kT9;
import X.C1324770kTA;
import X.C1324820kTF;
import X.C1324830kTG;
import X.C1324980kTV;
import X.C1325000kTX;
import X.C1325010kTY;
import X.C1325080kTf;
import X.C1325120kTj;
import X.C1325130kTk;
import X.C1325540kUP;
import X.C1325580kUT;
import X.C14HE;
import X.C20224513y4;
import X.C2244551CmQ;
import X.C405120Fnn;
import X.C555070Lj4;
import X.C920003bv;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS65S0100000_28;
import Y.AObjectS165S0100000_28;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ug.VideoCutDiversionTraceUtil;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.gson.Gson;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.experiment.VideoCutActivityEntranceSettings;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.material.VideoCutDetailApi;
import com.ss.android.ugc.aweme.material.VideoCutDetailUtils;
import com.ss.android.ugc.aweme.material.VideoCutDownloadStatusChangeEvent;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import com.ss.android.ugc.aweme.material.ui.MaterialDetailActivity;
import com.ss.android.ugc.aweme.material.ui.MaterialDetailPanel;
import com.ss.android.ugc.aweme.material.ui.videocut.VideoCutDetailPageViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class MaterialDetailActivity extends AmeSSActivity {
    public static final /* synthetic */ int P = 0;
    public ImageView A;
    public DmtTextView B;
    public ImmersionBar C;
    public View D;
    public boolean E;
    public boolean F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f11188J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public String f11189O;
    public ImageView b;
    public View c;
    public DmtTextView d;
    public ImageView e;
    public View f;
    public final Lazy h;
    public List<C1324830kTG> i;
    public final C1324820kTF j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public C1324760kT9 f11190m;
    public boolean n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f11191t;
    public String u;
    public String v;
    public String w;
    public String x;
    public LinearLayout y;
    public View z;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 382));

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        String stringExtra;
        NextLiveData nextLiveData;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        NextLiveData nextLiveData2;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams5;
        ViewGroup.MarginLayoutParams marginLayoutParams6;
        ViewGroup.MarginLayoutParams marginLayoutParams7;
        IABTestService iABTestServiceAbTestService;
        Integer numValueOf;
        NextLiveData nextLiveData3;
        Integer num;
        AbstractC1325470kUI<?> abstractC1325470kUI;
        List<MaterialStruct> items;
        ViewGroup.MarginLayoutParams marginLayoutParams8;
        User userLIZ;
        String name = MaterialDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        getWindow().requestFeature(12);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0fe6);
        EventBusWrapper.register(this);
        Intent intent = getIntent();
        this.k = intent != null ? intent.getStringExtra("enter_from") : null;
        Intent intent2 = getIntent();
        if (intent2 != null && intent2.hasExtra("station_tag")) {
            Intent intent3 = getIntent();
            String stringExtra2 = intent3 != null ? intent3.getStringExtra("station_tag") : null;
            this.l = stringExtra2;
            this.f11190m = stringExtra2 != null ? C1324760kT9.LJ.LIZ(stringExtra2) : null;
            Intent intent4 = getIntent();
            this.n = intent4 != null ? intent4.getBooleanExtra("is_me", false) : false;
            Intent intent5 = getIntent();
            this.o = intent5 != null ? intent5.getStringExtra("user_id") : null;
            Intent intent6 = getIntent();
            this.p = intent6 != null ? intent6.getStringExtra("sec_user_id") : null;
            Intent intent7 = getIntent();
            this.q = intent7 != null ? intent7.getStringExtra("key_music_id") : null;
            Intent intent8 = getIntent();
            this.r = intent8 != null ? intent8.getStringExtra("from_group_id") : null;
            Intent intent9 = getIntent();
            this.s = intent9 != null ? intent9.getStringExtra("mv_source") : null;
            Intent intent10 = getIntent();
            this.w = intent10 != null ? intent10.getStringExtra("enter_way") : null;
        } else if (k4()) {
            C1324760kT9 c1324760kT9LIZ = C1324760kT9.LJ.LIZ(String.valueOf(System.currentTimeMillis()));
            if (c1324760kT9LIZ != null) {
                c1324760kT9LIZ.LIZIZ = new C1325000kTX();
                c1324760kT9LIZ.LIZ(0);
            } else {
                c1324760kT9LIZ = null;
            }
            this.f11190m = c1324760kT9LIZ;
            Intent intent11 = getIntent();
            if (intent11 == null || (stringExtra = intent11.getStringExtra("award")) == null || !(!Intrinsics.areEqual(stringExtra, "0"))) {
                stringExtra = "";
            }
            this.f11191t = stringExtra;
            Intent intent12 = getIntent();
            this.u = intent12 != null ? intent12.getStringExtra("award_unit") : null;
            Intent intent13 = getIntent();
            this.v = intent13 != null ? intent13.getStringExtra("activity_info") : null;
        } else {
            Intent intent14 = getIntent();
            String stringExtra3 = intent14 != null ? intent14.getStringExtra("template_id") : null;
            if (StringUtilKt.isNotNullOrEmpty(stringExtra3)) {
                C1324770kTA c1324770kTA = C1324760kT9.LJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("single_template_");
                sb.append(stringExtra3);
                C1324760kT9 c1324760kT9LIZ2 = c1324770kTA.LIZ(StringBuilderCache.release(sb));
                if (c1324760kT9LIZ2 == null) {
                    c1324760kT9LIZ2 = null;
                } else {
                    final long j = stringExtra3 != null ? Long.parseLong(stringExtra3) : 0L;
                    c1324760kT9LIZ2.LIZIZ = new AbstractC1325470kUI<MaterialStruct>(j) { // from class: X.0kTY
                        public final long c;
                        public boolean d;

                        @Override // X.AbstractC1023460cdB
                        public final boolean isHasMore() {
                            return !this.d;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.AbstractC1023460cdB
                        public final List<MaterialStruct> getItems() {
                            List<MaterialStruct> listMutableListOf;
                            T t2 = this.mData;
                            if (t2 == 0 || (listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(t2)) == null) {
                                return new ArrayList();
                            }
                            return listMutableListOf;
                        }

                        {
                            super(0, 0);
                            this.c = j;
                        }

                        @Override // X.C0G80
                        public final void handleData(Object obj) {
                            super.handleData(obj);
                            this.d = true;
                            C1324770kTA c1324770kTA2 = C1324760kT9.LJ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("single_template_");
                            sb2.append(this.c);
                            C1324760kT9 c1324760kT9LIZ3 = c1324770kTA2.LIZ(StringBuilderCache.release(sb2));
                            if (c1324760kT9LIZ3 != null) {
                                c1324760kT9LIZ3.LIZ(0);
                            }
                        }

                        @Override // X.AbstractC1325470kUI
                        public final MaterialStruct LJIILL(C1325110kTi param) throws ExecutionException, InterruptedException {
                            C399790FfC c399790FfC;
                            C1325190kTq c1325190kTqLIZ;
                            Intrinsics.checkNotNullParameter(param, "param");
                            C1325050kTc c1325050kTc = VideoCutDetailApi.LIZ;
                            String json = GsonProtectorUtils.toJson(new Gson(), CollectionsKt__CollectionsJVMKt.listOf(new C897603Vz(this.c, 1)));
                            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                            String strLIZIZ = C1324910kTO.LIZIZ();
                            String strLIZJ = C1006140cBF.LIZJ();
                            MaterialStruct materialStruct = null;
                            String effectSdkVersion = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).momentsService().getEffectSdkVersion();
                            c1325050kTc.getClass();
                            C20984083v c20984083v = C1325050kTc.LIZIZ.getMergedMvDetail(json, strLIZIZ, strLIZJ, 6, effectSdkVersion, false).get();
                            Intrinsics.checkNotNullExpressionValue(c20984083v, "get(...)");
                            ArrayList<C399790FfC> arrayListLIZIZ = c20984083v.LIZIZ();
                            if (arrayListLIZIZ != null && (c399790FfC = (C399790FfC) CollectionsKt___CollectionsKt.first((List) arrayListLIZIZ)) != null && (c1325190kTqLIZ = c399790FfC.LIZ()) != null) {
                                materialStruct = new MaterialStruct(String.valueOf(c1325190kTqLIZ.LJIIIZ()), Long.valueOf(c1325190kTqLIZ.LJI()), Long.valueOf(c1325190kTqLIZ.LJIJJLI()), c1325190kTqLIZ.LJIL(), c1325190kTqLIZ.LJIJJ(), c1325190kTqLIZ.LIZ(), c1325190kTqLIZ.LIZJ(), null, Long.valueOf(c399790FfC.LIZIZ()), 0, c1325190kTqLIZ.LJJ(), c1325190kTqLIZ.LJIIIIZZ(), c1325190kTqLIZ.LJIILIIL(), c1325190kTqLIZ.LJIILJJIL(), c1325190kTqLIZ.LJIJ(), c1325190kTqLIZ.LIZLLL());
                            }
                            Intrinsics.checkNotNull(materialStruct);
                            return materialStruct;
                        }
                    };
                }
                this.f11190m = c1324760kT9LIZ2;
            }
            Intent intent15 = getIntent();
            this.x = intent15 != null ? intent15.getStringExtra("extra_params") : null;
        }
        ViewStub viewStub = (ViewStub) findViewById(R.id._43m_res_0x7f0ac951);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d0fe5);
        try {
            Result.m1866constructorimpl(viewStub.inflate());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.ui.mat7", "inv", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        View viewFindViewById = findViewById(R.id.ql8);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.b = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.pnj);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.c = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id._2to_res_0x7f0abb25);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.d = (DmtTextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ntm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.e = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.hgj);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.f = viewFindViewById5;
        this.D = findViewById(R.id.iv__res_0x7f0a3cff);
        if (this.n) {
            View view = this.f;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editMore");
                view = null;
            }
            view.setVisibility(0);
        }
        if (Intrinsics.areEqual(this.k, "music_list")) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "music_list");
            eventMapBuilderNewBuilder.appendParam("bottom_page", "video_feed_enter");
            eventMapBuilderNewBuilder.appendParam("btn_type", "2");
            MaterialStruct materialStructA4 = a4();
            eventMapBuilderNewBuilder.appendParam("group_id", materialStructA4 != null ? materialStructA4.LJFF() : null);
            MaterialStruct materialStructA42 = a4();
            eventMapBuilderNewBuilder.appendParam("author_id", (materialStructA42 == null || (userLIZ = materialStructA42.LIZ()) == null) ? null : userLIZ.getUid());
            eventMapBuilderNewBuilder.appendParam("video_rank", ProfileManager.VERSION);
            try {
                JSONObject jSONObject = new JSONObject(this.x);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    eventMapBuilderNewBuilder.appendParam(next, jSONObject.get(next));
                }
                Result.m1866constructorimpl(jSONObject);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mat.ui.mat7", "msho4bts", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("shoot_btn_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.material.ui.MaterialDetailActivity", "com.ss.android.ugc.aweme.material.ui.MaterialDetailActivity", "mobShootBtnShow", "()V", "0");
        }
        View viewFindViewById6 = findViewById(R.id.h7d);
        if (viewFindViewById6 != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById6.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams8 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                int i = C14HE.LJIIL;
                C920003bv.LIZ.getClass();
                marginLayoutParams8.height = C14HE.LJ(this);
            } else {
                marginLayoutParams8 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById6, marginLayoutParams8);
        }
        View view2 = this.c;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llOpenVideoCut");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new DebounceOnClickListener() { // from class: X.0kSz
            {
                super(500L);
            }

            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view3) {
                String uid;
                String strLJFF;
                String strLJFF2;
                String str;
                String str2;
                String queryParameter;
                String queryParameter2;
                Long lValueOf;
                String strLJFF3;
                Uri data;
                String strLJFF4;
                String strLJFF5;
                User userLIZ2;
                String uid2;
                String strLJFF6;
                String str3;
                User userLIZ3;
                String uid3;
                User userLIZ4;
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder2, "newBuilder(...)");
                MaterialDetailActivity materialDetailActivity = this.a;
                if (materialDetailActivity != null) {
                    C1325320kU3.LIZIZ(C1325320kU3.LIZLLL(materialDetailActivity), eventMapBuilderNewBuilder2);
                }
                eventMapBuilderNewBuilder2.appendParam("music_id", this.a.q);
                eventMapBuilderNewBuilder2.appendParam("group_id", this.a.r);
                MaterialStruct materialStructA43 = this.a.a4();
                if (materialStructA43 != null && (userLIZ4 = materialStructA43.LIZ()) != null) {
                    uid = userLIZ4.getUid();
                } else {
                    uid = null;
                }
                eventMapBuilderNewBuilder2.appendParam("author_id", uid);
                MaterialStruct materialStructA44 = this.a.a4();
                if (materialStructA44 != null) {
                    strLJFF = materialStructA44.LJFF();
                } else {
                    strLJFF = null;
                }
                eventMapBuilderNewBuilder2.appendParam("template_id", strLJFF);
                eventMapBuilderNewBuilder2.appendParam("template_type", "jianying");
                MaterialStruct materialStructA45 = this.a.a4();
                if (materialStructA45 != null) {
                    strLJFF2 = materialStructA45.LJFF();
                } else {
                    strLJFF2 = null;
                }
                eventMapBuilderNewBuilder2.appendParam("jianying_mv_id", strLJFF2);
                if (this.a.l4()) {
                    str = "same_template";
                } else {
                    str = "download_videocut";
                }
                eventMapBuilderNewBuilder2.appendParam("icon_type", str);
                if (this.a.l4()) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                eventMapBuilderNewBuilder2.appendParam("is_videocut_ready", str2);
                if (Intrinsics.areEqual(this.a.k, "music_list")) {
                    eventMapBuilderNewBuilder2.appendParam("enter_from", "music_list");
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_same_template", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.material.ui.MaterialDetailActivity", "com.ss.android.ugc.aweme.material.ui.MaterialDetailActivity$initView$3", "doClick", "(Landroid/view/View;)V", "0");
                if (this.a.l4()) {
                    MaterialDetailActivity materialDetailActivity2 = this.a;
                    materialDetailActivity2.getClass();
                    Lazy lazy = VideoCutDetailUtils.LIZIZ;
                    VideoCutDetailUtils.LJIILJJIL(materialDetailActivity2.X3());
                } else {
                    MaterialDetailActivity materialDetailActivity3 = this.a;
                    materialDetailActivity3.getClass();
                    if (!C1325540kUP.LJFF) {
                        if (materialDetailActivity3.k4()) {
                            MaterialStruct materialStructA46 = materialDetailActivity3.a4();
                            if (materialStructA46 != null && (strLJFF4 = materialStructA46.LJFF()) != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("videocut://template/detail?template_id=");
                                sb2.append(strLJFF4);
                                Uri.Builder builderBuildUpon = Uri.parse(StringBuilderCache.release(sb2)).buildUpon();
                                for (Map.Entry entry : ((LinkedHashMap) materialDetailActivity3.c4()).entrySet()) {
                                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                                }
                                String string = builderBuildUpon.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                ((VideoCutDetailPageViewModel) materialDetailActivity3.H.getValue()).Zk1(string, AFLambdaS386S0000000_28.get$arr$(79));
                            }
                        } else {
                            Intent intent16 = materialDetailActivity3.getIntent();
                            if (intent16 != null && (data = intent16.getData()) != null) {
                                queryParameter = data.getQueryParameter("download_url");
                                queryParameter2 = data.getQueryParameter("server_jump_lv_schema");
                            } else {
                                queryParameter = null;
                                queryParameter2 = null;
                            }
                            Lazy lazy2 = VideoCutDetailUtils.LIZIZ;
                            MaterialStruct materialStructA47 = materialDetailActivity3.a4();
                            if (materialStructA47 != null && (strLJFF3 = materialStructA47.LJFF()) != null) {
                                lValueOf = Long.valueOf(Long.parseLong(strLJFF3));
                            } else {
                                lValueOf = null;
                            }
                            VideoCutDetailUtils.LJIJI(new C1324990kTW(lValueOf, materialDetailActivity3.r, null, null, null, queryParameter, queryParameter2, materialDetailActivity3.X3(), 28));
                        }
                    }
                    MaterialDetailActivity materialDetailActivity4 = this.a;
                    materialDetailActivity4.getClass();
                    C1325540kUP.LIZ(materialDetailActivity4, (String) materialDetailActivity4.G.getValue(), null);
                }
                int i2 = 0;
                String str4 = "";
                if (TextUtils.equals(this.a.k, "douyin_profile")) {
                    EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder3.appendParam("is_install", this.a.l4() ? 1 : 0);
                    eventMapBuilderNewBuilder3.appendParam("video_type_id", 0);
                    MaterialStruct materialStructA48 = this.a.a4();
                    if (materialStructA48 == null || (strLJFF6 = materialStructA48.LJFF()) == null) {
                        strLJFF6 = "";
                    }
                    eventMapBuilderNewBuilder3.appendParam("template_id", strLJFF6);
                    MaterialStruct materialStructA49 = this.a.a4();
                    if (materialStructA49 != null && (userLIZ3 = materialStructA49.LIZ()) != null && (uid3 = userLIZ3.getUid()) != null) {
                        str4 = uid3;
                    }
                    eventMapBuilderNewBuilder3.appendParam("author_id", str4);
                    if (this.a.n) {
                        str3 = "personal_homepage";
                    } else {
                        str3 = "others_homepage";
                    }
                    eventMapBuilderNewBuilder3.appendParam("enter_from", str3);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("lv_template_shoot", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.material.ui.MaterialDetailActivity", "com.ss.android.ugc.aweme.material.ui.MaterialDetailActivity$initView$3", "doClick", "(Landroid/view/View;)V", "0");
                    return;
                }
                if (!TextUtils.equals(this.a.k, "douyin_friend")) {
                    return;
                }
                EventMapBuilder eventMapBuilderNewBuilder4 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder4.appendParam("is_install", this.a.l4() ? 1 : 0);
                eventMapBuilderNewBuilder4.appendParam("video_type_id", 0);
                MaterialStruct materialStructA410 = this.a.a4();
                if (materialStructA410 == null || (strLJFF5 = materialStructA410.LJFF()) == null) {
                    strLJFF5 = "";
                }
                eventMapBuilderNewBuilder4.appendParam("template_id", strLJFF5);
                MaterialStruct materialStructA411 = this.a.a4();
                if (materialStructA411 != null && (userLIZ2 = materialStructA411.LIZ()) != null && (uid2 = userLIZ2.getUid()) != null) {
                    str4 = uid2;
                }
                eventMapBuilderNewBuilder4.appendParam("author_id", str4);
                MaterialStruct materialStructA412 = this.a.a4();
                if (materialStructA412 != null) {
                    i2 = materialStructA412.j;
                }
                eventMapBuilderNewBuilder4.appendParam("in_search", i2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("lv_template_shoot", eventMapBuilderNewBuilder4.builder(), "com.ss.android.ugc.aweme.material.ui.MaterialDetailActivity", "com.ss.android.ugc.aweme.material.ui.MaterialDetailActivity$initView$3", "doClick", "(Landroid/view/View;)V", "0");
            }
        });
        ImageView imageView = this.b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backBtn");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3106));
        View view3 = this.f;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editMore");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS65S0100000_28(this, 53));
        C1324760kT9 c1324760kT9 = this.f11190m;
        if ((c1324760kT9 == null || (abstractC1325470kUI = c1324760kT9.LIZIZ) == null || (items = abstractC1325470kUI.getItems()) == null || items.isEmpty()) || a4() == null) {
            C1324760kT9 c1324760kT92 = this.f11190m;
            if (!((c1324760kT92 != null ? c1324760kT92.LIZIZ : null) instanceof C1325010kTY)) {
                if (!((c1324760kT92 != null ? c1324760kT92.LIZIZ : null) instanceof C1325000kTX)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("no available material data with tag: ");
                    sb2.append(this.l);
                    sb2.append(", current index: ");
                    C1324760kT9 c1324760kT93 = this.f11190m;
                    sb2.append((c1324760kT93 == null || (nextLiveData = c1324760kT93.LIZLLL) == null) ? null : nextLiveData.getValue());
                    CrashlyticsWrapper.log(6, "MaterialDetailActivity", StringBuilderCache.release(sb2));
                    finish();
                }
            }
        }
        Intrinsics.checkNotNullExpressionValue(findViewById(R.id._00y_res_0x7f0aafb6), "findViewById(...)");
        View viewFindViewById7 = findViewById(R.id.bottom_space);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        Intrinsics.checkNotNullExpressionValue(findViewById(R.id.viewpager), "findViewById(...)");
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.transparentStatusBar();
        this.C = immersionBarWith;
        ViewGroup.LayoutParams layoutParams2 = viewFindViewById7.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            int i2 = C14HE.LJIIL;
            C920003bv.LIZ.getClass();
            marginLayoutParams.height = C14HE.LJ(this);
        } else {
            marginLayoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById7, marginLayoutParams);
        ImageView imageView2 = this.b;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backBtn");
            imageView2 = null;
        }
        ImageView imageView3 = this.b;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backBtn");
            imageView3 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = imageView3.getLayoutParams();
        if (!(layoutParams3 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) == null) {
            marginLayoutParams2 = null;
        } else {
            marginLayoutParams2.topMargin += UIUtils.getStatusBarHeight(this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, marginLayoutParams2);
        View view4 = this.f;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editMore");
            view4 = null;
        }
        View view5 = this.f;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editMore");
            view5 = null;
        }
        ViewGroup.LayoutParams layoutParams4 = view5.getLayoutParams();
        if (!(layoutParams4 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4) == null) {
            marginLayoutParams3 = null;
        } else {
            marginLayoutParams3.topMargin += UIUtils.getStatusBarHeight(this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams3);
        final MaterialDetailPanel materialDetailPanelH4 = h4();
        View viewFindViewById8 = findViewById(R.id.rootview);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        materialDetailPanelH4.getClass();
        materialDetailPanelH4.b = viewFindViewById8;
        VerticalViewPager verticalViewPager = (VerticalViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById8, R.id.viewpager);
        materialDetailPanelH4.c = verticalViewPager;
        if (verticalViewPager != null) {
            verticalViewPager.setAdapter((PagerAdapter) materialDetailPanelH4.j.getValue());
        }
        VerticalViewPager verticalViewPager2 = materialDetailPanelH4.c;
        if (verticalViewPager2 != null) {
            verticalViewPager2.LJFF(new ViewPager.OnPageChangeListener() { // from class: X.0kSw
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i3) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i3, float f, int i4) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i3) {
                    C1324760kT9 c1324760kT94;
                    AbstractC1325470kUI<?> abstractC1325470kUI2;
                    InterfaceC1512505pI interfaceC1512505pI;
                    if (((PagerAdapter) materialDetailPanelH4.j.getValue()).getCount() - i3 <= 3 && (c1324760kT94 = materialDetailPanelH4.d) != null && (abstractC1325470kUI2 = c1324760kT94.LIZIZ) != null && abstractC1325470kUI2.isHasMore() && (interfaceC1512505pI = materialDetailPanelH4.e) != null) {
                        interfaceC1512505pI.loadMore();
                    }
                    MaterialDetailPanel materialDetailPanel = materialDetailPanelH4;
                    materialDetailPanel.getClass();
                    C1324760kT9 c1324760kT95 = materialDetailPanel.d;
                    if (c1324760kT95 != null) {
                        c1324760kT95.LIZ(i3);
                    }
                }
            });
        }
        C1324760kT9 c1324760kT94 = materialDetailPanelH4.d;
        int iIntValue = (c1324760kT94 == null || (nextLiveData3 = c1324760kT94.LIZLLL) == null || (num = (Integer) nextLiveData3.getValue()) == null) ? 0 : num.intValue();
        VerticalViewPager verticalViewPager3 = materialDetailPanelH4.c;
        if (verticalViewPager3 != null) {
            verticalViewPager3.setCurrentItem(iIntValue);
        }
        C1324760kT9 c1324760kT95 = this.f11190m;
        AbstractC1325470kUI<?> abstractC1325470kUI2 = c1324760kT95 != null ? c1324760kT95.LIZIZ : null;
        if ((abstractC1325470kUI2 instanceof C1325120kTj) && abstractC1325470kUI2 != null) {
            ((C2244551CmQ) this.f11188J.getValue()).bindModel(abstractC1325470kUI2);
            ((C2244551CmQ) this.f11188J.getValue()).LJJ(h4());
            h4().e = new InterfaceC1512505pI() { // from class: X.0kTl
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    C2244551CmQ c2244551CmQ = (C2244551CmQ) this.a.f11188J.getValue();
                    C1325120kTj c1325120kTj = (C1325120kTj) c2244551CmQ.mModel;
                    if (c1325120kTj != null && c1325120kTj.isHasMore()) {
                        String strCutsameSdkVersion = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).configService().shortVideoConfig().cutsameSdkVersion();
                        Intrinsics.checkNotNullExpressionValue(strCutsameSdkVersion, "cutsameSdkVersion(...)");
                        c2244551CmQ.sendRequest(4, new C1325160kTn(c1325120kTj.c, c1325120kTj.d, strCutsameSdkVersion, c1325120kTj.a, false, c1325120kTj.b));
                    }
                }
            };
        }
        C1324760kT9 c1324760kT96 = this.f11190m;
        AbstractC1325470kUI<?> abstractC1325470kUI3 = c1324760kT96 != null ? c1324760kT96.LIZIZ : null;
        if ((abstractC1325470kUI3 instanceof C1325130kTk) && abstractC1325470kUI3 != null) {
            ((C2244551CmQ) this.L.getValue()).bindModel(abstractC1325470kUI3);
            ((C2244551CmQ) this.L.getValue()).LJJ(h4());
            h4().e = new InterfaceC1512505pI() { // from class: X.0kT3
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    C1324750kT8 c1324750kT8 = (C1324750kT8) this.a.L.getValue();
                    MaterialDetailActivity materialDetailActivity = this.a;
                    c1324750kT8.LJJJJZI(materialDetailActivity.o, materialDetailActivity.p);
                }
            };
        }
        C1324760kT9 c1324760kT97 = this.f11190m;
        AbstractC1325470kUI<?> abstractC1325470kUI4 = c1324760kT97 != null ? c1324760kT97.LIZIZ : null;
        if ((abstractC1325470kUI4 instanceof C1325080kTf) && abstractC1325470kUI4 != null) {
            ((C2244551CmQ) this.K.getValue()).bindModel(abstractC1325470kUI4);
            ((C2244551CmQ) this.K.getValue()).LJJ(h4());
            h4().e = null;
        }
        C1324760kT9 c1324760kT98 = this.f11190m;
        AbstractC1325470kUI<?> abstractC1325470kUI5 = c1324760kT98 != null ? c1324760kT98.LIZIZ : null;
        if ((abstractC1325470kUI5 instanceof C1325010kTY) && abstractC1325470kUI5 != null) {
            ((C2244551CmQ) this.M.getValue()).bindModel(abstractC1325470kUI5);
            ((C2244551CmQ) this.M.getValue()).LJJ(h4());
            h4().LIZ(new ALambdaS859S0100000_28(this, 381));
            ((C1324710kT4) this.M.getValue()).initData();
        }
        C1324760kT9 c1324760kT99 = this.f11190m;
        AbstractC1325470kUI<?> abstractC1325470kUI6 = c1324760kT99 != null ? c1324760kT99.LIZIZ : null;
        if ((abstractC1325470kUI6 instanceof C1325000kTX) && abstractC1325470kUI6 != null) {
            ((C2244551CmQ) this.N.getValue()).bindModel(abstractC1325470kUI6);
            ((C2244551CmQ) this.N.getValue()).LJJ(h4());
            h4().e = new InterfaceC1512505pI() { // from class: X.0kT1
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    C2244551CmQ c2244551CmQ = (C2244551CmQ) this.a.N.getValue();
                    String str = this.a.k;
                    if (str == null) {
                        str = "";
                    }
                    c2244551CmQ.getClass();
                    C1325000kTX c1325000kTX = (C1325000kTX) c2244551CmQ.mModel;
                    if (c1325000kTX != null) {
                        c2244551CmQ.sendRequest(4, c1325000kTX.LJIIZILJ(str));
                    }
                }
            };
            h4().LIZ(new ALambdaS859S0100000_28(this, 380));
            C1324690kT2 c1324690kT2 = (C1324690kT2) this.N.getValue();
            String str = this.k;
            if (str == null) {
                str = "";
            }
            c1324690kT2.LJJJJZI(str);
        }
        DmtTextView dmtTextView = this.d;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOpenVideoCut");
            dmtTextView = null;
        }
        dmtTextView.setText(Z3());
        if (k4()) {
            String str2 = this.u;
            Resources resources = getResources();
            if (Intrinsics.areEqual(str2, resources != null ? resources.getString(R.string.__res_0x7f112da3) : null)) {
                numValueOf = Integer.valueOf(R.drawable.__res_0x7f081df0);
            } else {
                Resources resources2 = getResources();
                if (Intrinsics.areEqual(str2, resources2 != null ? resources2.getString(R.string.__res_0x7f112e3d) : null)) {
                    numValueOf = Integer.valueOf(R.drawable.__res_0x7f081dfc);
                }
            }
            if (numValueOf != null) {
                int iIntValue2 = numValueOf.intValue();
                ImageView imageView4 = this.e;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivVideoCutLogo");
                    imageView4 = null;
                }
                imageView4.setImageResource(iIntValue2);
            }
        }
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3105));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView dmtStatusViewD4 = d4();
        if (dmtStatusViewD4 != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            dmtStatusViewD4.setBuilder(builderCreateDefaultBuilder);
        }
        DmtStatusView dmtStatusViewD42 = d4();
        if (dmtStatusViewD42 != null) {
            dmtStatusViewD42.setForceDarkTheme(Boolean.TRUE);
        }
        if (!l4()) {
            C1325540kUP.LIZJ(this);
            j4();
        } else {
            o4();
        }
        this.y = (LinearLayout) findViewById(R.id.pfc);
        this.z = findViewById(R.id.divider);
        this.A = (ImageView) findViewById(R.id.mrv);
        this.B = (DmtTextView) findViewById(R.id._1yn_res_0x7f0ab5a2);
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if ((orNull == null || (iABTestServiceAbTestService = orNull.abTestService()) == null || !iABTestServiceAbTestService.useTopEndCollectUI()) && !k4()) {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", "personal_page");
            eventMapBuilderNewBuilder2.appendParam("mv_type", "jianying");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_icon_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.material.ui.MaterialDetailActivity", "com.ss.android.ugc.aweme.material.ui.MaterialDetailActivity", "initCollectUI", "()V", "0");
            C1324760kT9 c1324760kT910 = this.f11190m;
            if (c1324760kT910 != null && (nextLiveData2 = c1324760kT910.LIZLLL) != null) {
                nextLiveData2.observe(this, new C1311904y2(new ALambdaS912S0100000_28(this, 194)));
            }
            LinearLayout linearLayout = this.y;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS65S0100000_28(this, 52));
            }
            ((VideoCutDetailPageViewModel) this.H.getValue()).g.observe(this, new C1311904y2(new ALambdaS912S0100000_28(this, 195)));
        } else {
            LinearLayout linearLayout2 = this.y;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            View view6 = this.z;
            if (view6 != null) {
                view6.setVisibility(8);
            }
        }
        if (ABManager.getInstance().getBooleanValue(true, "enable_template_creator_activity_entrance", 31744, false)) {
            TrackerAttributionWrapper.LIZLLL("lv_creater_entrance_show", "com.ss.android.ugc.aweme.material.ui.MaterialDetailActivity", "com.ss.android.ugc.aweme.material.ui.MaterialDetailActivity", "initActivityJump", "()V", "0");
            ((ImageView) _$_findCachedViewById(R.id.miv)).setVisibility(0);
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.miv);
            ViewGroup.LayoutParams layoutParams5 = _$_findCachedViewById(R.id.miv).getLayoutParams();
            if (!(layoutParams5 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams7 = (ViewGroup.MarginLayoutParams) layoutParams5) == null) {
                marginLayoutParams7 = null;
            } else {
                marginLayoutParams7.topMargin += UIUtils.getStatusBarHeight(this);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById, marginLayoutParams7);
            RemoteImageView remoteImageView = (RemoteImageView) _$_findCachedViewById(R.id.miv);
            String iconUrl = ((VideoCutActivityEntranceSettings.Config) VideoCutActivityEntranceSettings.LIZIZ.getValue()).getIconUrl();
            FrescoHelper.bindImage(remoteImageView, iconUrl != null ? iconUrl : "");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.miv), new ACListenerS40S0100000_2(this, 3104));
        }
        int i3 = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        if (C14HE.LJIIIZ(this) < 52) {
            LinearLayout linearLayout3 = this.y;
            if (linearLayout3 != null) {
                ViewGroup.LayoutParams layoutParams6 = linearLayout3.getLayoutParams();
                if (!(layoutParams6 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams6) == null) {
                    marginLayoutParams6 = null;
                } else {
                    marginLayoutParams6.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, marginLayoutParams6);
            }
            View view7 = this.D;
            if (view7 != null) {
                ViewGroup.LayoutParams layoutParams7 = view7.getLayoutParams();
                if (!(layoutParams7 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams7) == null) {
                    marginLayoutParams5 = null;
                } else {
                    marginLayoutParams5.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view7, marginLayoutParams5);
            }
            View view8 = this.c;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llOpenVideoCut");
                view8 = null;
            }
            ViewGroup.LayoutParams layoutParams8 = view8.getLayoutParams();
            if (!(layoutParams8 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams8) == null) {
                marginLayoutParams4 = null;
            } else {
                marginLayoutParams4.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view8, marginLayoutParams4);
        }
        CrashlyticsWrapper.log("MaterialDetailActivity", "tryShowLVTaskToast ");
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        String str3 = this.k;
        if (str3 != null && StringsKt__StringsJVMKt.startsWith$default(str3, "ug_link_awe", false, 2, null) && VideoCutDetailUtils.LJIIIIZZ().getBoolean("show_lv_task_toast", true)) {
            DuxToast.showText(this, R.string.__res_0x7f112e1e);
            VideoCutDetailUtils.LJIIIIZZ().storeBoolean("show_lv_task_toast", false);
        }
        ((VideoCutDetailPageViewModel) this.H.getValue()).e.observe(this, new AObjectS165S0100000_28(this, 86));
    }

    static {
        new MutableLiveData();
    }

    public final boolean l4() {
        return ToolUtils.isInstalledApp(this, "com.lemon.lv");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        this.f11189O = VideoCutDiversionTraceUtil.EXIT_TYPE_EXIT;
        super.onBackPressed();
    }

    public final void Y3() {
        View view = this.D;
        if (view != null) {
            view.setVisibility(8);
        }
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        VideoCutDetailUtils.LJFF();
    }

    public final DmtStatusView d4() {
        return (DmtStatusView) this.g.getValue();
    }

    public final MaterialDetailPanel h4() {
        return (MaterialDetailPanel) this.I.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        ImmersionBar immersionBar = this.C;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        String strLJFF;
        if (this.F) {
            MaterialStruct materialStructA4 = a4();
            if (materialStructA4 == null || (strLJFF = materialStructA4.LJFF()) == null) {
                strLJFF = "";
            }
            EventBusWrapper.post(new C405120Fnn(strLJFF));
        }
        super.finish();
    }

    public final boolean k4() {
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        String str = this.k;
        if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "ug_link_awe", false, 2, null)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        String strLJFF;
        super.onPause();
        String str = this.f11189O;
        String str2 = this.r;
        MaterialStruct materialStructA4 = a4();
        if (materialStructA4 != null) {
            strLJFF = materialStructA4.LJFF();
        } else {
            strLJFF = null;
        }
        VideoCutDiversionTraceUtil.endRecodeOnExitMiddlePage(str, null, str2, null, strLJFF);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void r4() {
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        if (VideoCutDetailUtils.LIZJ()) {
            View view = this.D;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.D;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 3102));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final MaterialStruct a4() {
        Integer num;
        int iIntValue;
        AbstractC1325470kUI<?> abstractC1325470kUI;
        List<MaterialStruct> items;
        AbstractC1325470kUI<?> abstractC1325470kUI2;
        List<MaterialStruct> items2;
        C1324760kT9 c1324760kT9 = this.f11190m;
        if (c1324760kT9 != null && (num = (Integer) c1324760kT9.LIZLLL.getValue()) != null && (iIntValue = num.intValue()) >= 0 && (abstractC1325470kUI = c1324760kT9.LIZIZ) != null && (items = abstractC1325470kUI.getItems()) != null && iIntValue < items.size() && (abstractC1325470kUI2 = c1324760kT9.LIZIZ) != null && (items2 = abstractC1325470kUI2.getItems()) != null) {
            return items2.get(iIntValue);
        }
        return null;
    }

    public final void j4() {
        if (l4()) {
            return;
        }
        DmtStatusView dmtStatusViewD4 = d4();
        if (dmtStatusViewD4 != null) {
            dmtStatusViewD4.showLoading();
        }
        if (!NetworkUtils.isNetworkAvailable(this)) {
            DmtStatusView dmtStatusViewD42 = d4();
            if (dmtStatusViewD42 != null) {
                dmtStatusViewD42.showError();
                return;
            }
            return;
        }
        ((VideoCutDetailPageViewModel) this.H.getValue()).al1();
    }

    public final void o4() {
        q4(100);
        DmtTextView dmtTextView = this.d;
        ImageView imageView = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOpenVideoCut");
            dmtTextView = null;
        }
        dmtTextView.setText(Z3());
        ImageView imageView2 = this.e;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivVideoCutLogo");
        } else {
            imageView = imageView2;
        }
        imageView.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.ui.mat7", "com_ss_android_ugc_aweme_material_ui_MaterialDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mat.ui.mat7", "com_ss_android_ugc_aweme_material_ui_MaterialDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005b A[PHI: r0
      0x005b: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v9 java.lang.String), (r0v13 java.lang.String) binds: [B:21:0x0058, B:14:0x0042, B:9:0x0028] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String Z3() {
        /*
            r6 = this;
            boolean r0 = r6.k4()
            java.lang.String r5 = ""
            if (r0 == 0) goto L45
            boolean r1 = r6.l4()
            r4 = 1
            r3 = 0
            r0 = 2
            if (r1 == 0) goto L2b
            android.content.res.Resources r2 = r6.getResources()
            if (r2 == 0) goto L2a
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = r6.u
            r1[r3] = r0
            java.lang.String r0 = r6.f11191t
            r1[r4] = r0
            r0 = 2131832349(0x7f112e1d, float:1.929775E38)
            java.lang.String r0 = r2.getString(r0, r1)
            if (r0 != 0) goto L5b
        L2a:
            return r5
        L2b:
            android.content.res.Resources r2 = r6.getResources()
            if (r2 == 0) goto L2a
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = r6.u
            r1[r3] = r0
            java.lang.String r0 = r6.f11191t
            r1[r4] = r0
            r0 = 2131832242(0x7f112db2, float:1.9297532E38)
            java.lang.String r0 = r2.getString(r0, r1)
            if (r0 != 0) goto L5b
            return r5
        L45:
            boolean r0 = r6.l4()
            if (r0 != 0) goto L5c
            android.content.res.Resources r1 = r6.getResources()
            if (r1 == 0) goto L2a
            r0 = 2131832244(0x7f112db4, float:1.9297536E38)
            java.lang.String r0 = r1.getString(r0)
            if (r0 != 0) goto L5b
            return r5
        L5b:
            return r0
        L5c:
            java.lang.String r5 = "剪同款"
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.material.ui.MaterialDetailActivity.Z3():java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        Intent intent;
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        Intent intent2 = getIntent();
        String str = "";
        if ((intent2 == null || (stringExtra = intent2.getStringExtra("diversion_enter_from")) == null) && ((intent = getIntent()) == null || (stringExtra = intent.getStringExtra("enter_from")) == null)) {
            stringExtra = "";
        }
        Intent intent3 = getIntent();
        if (intent3 != null && (stringExtra3 = intent3.getStringExtra("from_entrance")) != null) {
            str = stringExtra3;
        } else {
            Intent intent4 = getIntent();
            if (intent4 != null && (stringExtra2 = intent4.getStringExtra("enter_from")) != null) {
                str = stringExtra2;
            }
        }
        VideoCutDiversionTraceUtil.beginRecordOnEnterMiddlePage(stringExtra, str);
    }

    public MaterialDetailActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 384));
        this.j = new C1324820kTF(0);
        this.G = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 379));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 385));
        this.I = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 383));
        this.f11188J = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(746));
        this.K = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS326S0000000_28.get$arr$(385));
        this.L = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS326S0000000_28.get$arr$(387));
        this.M = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS326S0000000_28.get$arr$(386));
        this.N = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS326S0000000_28.get$arr$(384));
        this.f11189O = VideoCutDiversionTraceUtil.LIZIZ;
    }

    public final C1324980kTV X3() throws JSONException {
        String str;
        String queryParameter;
        Intent intent;
        String stringExtra;
        Intent intent2;
        String stringExtra2;
        Uri data;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mv_source", this.s);
        jSONObject.put("videocut_group_id", this.r);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (Intrinsics.areEqual(this.k, "music_list")) {
            str = this.k;
        } else {
            str = "aweme_template";
        }
        Intent intent3 = getIntent();
        String strLJFF = null;
        if (intent3 != null && (data = intent3.getData()) != null) {
            queryParameter = data.getQueryParameter("server_jump_lv_schema");
        } else {
            queryParameter = null;
        }
        MaterialStruct materialStructA4 = a4();
        if (materialStructA4 != null) {
            strLJFF = materialStructA4.LJFF();
        }
        String str2 = this.r;
        String str3 = this.k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MaterialStruct materialStructA42 = a4();
        if (materialStructA42 != null) {
            Integer numValueOf = Integer.valueOf(materialStructA42.LIZLLL());
            if (numValueOf.intValue() != -1) {
                linkedHashMap.put("free_paid_template", String.valueOf(numValueOf.intValue()));
            }
        }
        Intent intent4 = getIntent();
        String str4 = "";
        if ((intent4 == null || (stringExtra = intent4.getStringExtra("from_entrance")) == null) && ((intent = getIntent()) == null || (stringExtra = intent.getStringExtra("enter_from")) == null)) {
            stringExtra = "";
        }
        linkedHashMap.put("from_entrance", stringExtra);
        Intent intent5 = getIntent();
        if ((intent5 != null && (stringExtra2 = intent5.getStringExtra("diversion_enter_from")) != null) || ((intent2 = getIntent()) != null && (stringExtra2 = intent2.getStringExtra("enter_from")) != null)) {
            str4 = stringExtra2;
        }
        linkedHashMap.put("diversion_enter_from", str4);
        if (k4()) {
            linkedHashMap.putAll(c4());
        }
        return new C1324980kTV(queryParameter, this, strLJFF, str2, "", str, str3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, String> c4() {
        Object objCreateFailure;
        NextLiveData nextLiveData;
        Integer num;
        AbstractC1325470kUI<?> abstractC1325470kUI;
        List<MaterialStruct> items;
        List listLIZLLL;
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.f11191t;
        if (str != null) {
            linkedHashMap.put("award", str);
        }
        String str2 = this.u;
        if (str2 != null) {
            linkedHashMap.put("award_unit", str2);
        }
        String str3 = this.v;
        if (str3 != null) {
            linkedHashMap.put("activity_info", str3);
        }
        linkedHashMap.put("full_url", "https://lv-api.ulikecam.com/lv/v1/replicate/multi_get_templates?uglink_min_version=8.3.0");
        linkedHashMap.put("task_system", ProfileManager.VERSION);
        linkedHashMap.put("button_name", "to_videocut");
        String str4 = this.k;
        if (str4 == null) {
            str4 = "";
        }
        linkedHashMap.put("enter_from", str4);
        boolean z2 = false;
        String str5 = null;
        try {
            ArrayList arrayList = new ArrayList();
            C1324760kT9 c1324760kT9 = this.f11190m;
            if (c1324760kT9 != null && (nextLiveData = c1324760kT9.LIZLLL) != null && (num = (Integer) nextLiveData.getValue()) != null) {
                int iIntValue = num.intValue();
                C1324760kT9 c1324760kT92 = this.f11190m;
                if (c1324760kT92 != null && (abstractC1325470kUI = c1324760kT92.LIZIZ) != null && (items = abstractC1325470kUI.getItems()) != null && (listLIZLLL = C20224513y4.LIZLLL(iIntValue + 1, 10, items)) != null) {
                    Iterator it = listLIZLLL.iterator();
                    while (it.hasNext()) {
                        String strLJFF = ((MaterialStruct) it.next()).LJFF();
                        if (strLJFF != null) {
                            if (strLJFF.length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                strLJFF = null;
                            }
                            if (strLJFF != null) {
                                arrayList.add(strLJFF);
                            }
                        }
                    }
                }
            }
            objCreateFailure = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.ui.mat7", "gmortemid", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str6 = (String) objCreateFailure;
        if (str6 != null) {
            if (str6.length() > 0) {
                z2 = true;
            }
            if (z2) {
                str5 = str6;
            }
            if (str5 != null) {
                linkedHashMap.put("more_template_id", str5);
            }
        }
        return linkedHashMap;
    }

    public final void q4(int i) {
        Drawable drawable = ((ImageView) findViewById(R.id.m_v_res_0x7f0a5974)).getDrawable();
        if ((drawable instanceof ClipDrawable) && drawable != null) {
            drawable.setLevel(i * 100);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.miv));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(R.id.miv);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(R.id.miv), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void t4(MaterialStruct materialStruct) {
        int i;
        int i2;
        if (materialStruct != null) {
            ImageView imageView = this.A;
            if (imageView != null) {
                if (materialStruct.LJIILJJIL()) {
                    i2 = R.drawable.__res_0x7f081dfd;
                } else {
                    i2 = R.drawable.__res_0x7f081dfe;
                }
                imageView.setImageResource(i2);
            }
            DmtTextView dmtTextView = this.B;
            if (dmtTextView != null) {
                if (materialStruct.LJIILJJIL()) {
                    i = R.string.__res_0x7f112dea;
                } else {
                    i = R.string.__res_0x7f112da5;
                }
                dmtTextView.setText(C555070Lj4.LIZIZ(i));
            }
        }
    }

    public final void n4(String str) {
        long jLongValue;
        String uid;
        String str2;
        User userLIZ;
        String strLJFF;
        Long lSafeToLong;
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        boolean zL4 = l4();
        MaterialStruct materialStructA4 = a4();
        if (materialStructA4 != null && (strLJFF = materialStructA4.LJFF()) != null && (lSafeToLong = ExtKt.safeToLong(strLJFF)) != null) {
            jLongValue = lSafeToLong.longValue();
        } else {
            jLongValue = 0;
        }
        MaterialStruct materialStructA42 = a4();
        if (materialStructA42 == null || (userLIZ = materialStructA42.LIZ()) == null || (uid = userLIZ.getUid()) == null) {
            uid = "";
        }
        if (TextUtils.equals(this.k, "douyin_profile")) {
            str2 = "template_creator";
        } else if (TextUtils.equals(this.k, "douyin_friend")) {
            str2 = "inspiration";
        } else {
            str2 = null;
        }
        VideoCutDetailUtils.LJIIL(str, zL4 ? 1 : 0, 0, jLongValue, uid, "0", str2, null, null, 384);
    }

    @Subscribe
    public final void onVideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent event) throws Resources.NotFoundException {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoCutDownloadStatusChangeEvent, ");
        sb.append(event);
        CrashlyticsWrapper.log("MaterialDetailActivity", StringBuilderCache.release(sb));
        ImageView imageView = null;
        switch (C1325580kUT.LIZ[event.LIZ.ordinal()]) {
            case 1:
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start download: ");
                sb2.append((String) this.G.getValue());
                CrashlyticsWrapper.log(4, "MaterialDetailActivity", StringBuilderCache.release(sb2));
                n4("download_start");
                break;
            case 2:
                q4(event.LIZJ);
                DmtTextView dmtTextView = this.d;
                if (dmtTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvOpenVideoCut");
                    dmtTextView = null;
                }
                Resources resources = getResources();
                if (resources != null) {
                    string2 = resources.getString(R.string.__res_0x7f112db5, Integer.valueOf(event.LIZJ));
                } else {
                    string2 = null;
                }
                dmtTextView.setText(string2);
                ImageView imageView2 = this.e;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivVideoCutLogo");
                } else {
                    imageView = imageView2;
                }
                imageView.setVisibility(8);
                r4();
                Lazy lazy = VideoCutDetailUtils.LIZIZ;
                VideoCutDetailUtils.LJFF();
                this.E = true;
                break;
            case 3:
                q4(event.LIZJ);
                DmtTextView dmtTextView2 = this.d;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvOpenVideoCut");
                    dmtTextView2 = null;
                }
                Resources resources2 = getResources();
                if (resources2 != null) {
                    string = resources2.getString(R.string.__res_0x7f112db3, Integer.valueOf(event.LIZJ));
                } else {
                    string = null;
                }
                dmtTextView2.setText(string);
                ImageView imageView3 = this.e;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivVideoCutLogo");
                } else {
                    imageView = imageView3;
                }
                imageView.setVisibility(8);
                r4();
                this.E = true;
                n4("download_suspend");
                break;
            case 4:
                o4();
                Y3();
                n4("download_finish");
                this.E = false;
                break;
            case 5:
                CrashlyticsWrapper.log(4, "MaterialDetailActivity", "installed");
                o4();
                Y3();
                this.E = false;
                break;
            case 6:
                o4();
                Y3();
                if (this.E) {
                    n4("download_cancel");
                }
                this.E = false;
                break;
            default:
                o4();
                Y3();
                this.E = false;
                break;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MaterialDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
