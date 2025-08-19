package com.ss.android.ugc.aweme.im.sdk.chat.location;

import X.AbstractActivityC207510161x;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1435805cv;
import X.C162C;
import X.C162L;
import X.C1720800ulv;
import X.InterfaceC10701040i;
import X.InterfaceC1847080y3b;
import Y.ACListenerS79S0100000_42;
import Y.AObjectS179S0100000_42;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayBasicExtensionKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aha.util.Coordinate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.ug.sdk.poi.model.PoiItem;
import com.bytedane.aweme.map.api.OnMapScreenShotListener;
import com.bytedane.aweme.map.api.data.MyLocationChangeListener;
import com.bytedane.aweme.map.api.data.MyLocationConfig;
import com.bytedane.aweme.map.api.data.SimpleLatLng;
import com.bytedane.aweme.map.api.service.CameraChangeListener;
import com.bytedane.aweme.map.api.service.IMapStrategy;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFixTalkBackDetailPageSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.location.LocationSendActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.location.abtest.LocationSearchSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiSearchActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.location.view.LocationAvatarView;
import com.ss.android.ugc.aweme.im.sdk.chat.location.view.MapContainerLayout;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS69S1300000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class LocationSendActivity extends AbstractActivityC207510161x {
    public static final /* synthetic */ int y = 0;
    public SimpleLatLng e;
    public String f;
    public String g;
    public ImTextTitleBar h;
    public TextView i;
    public TextView j;
    public RecyclerView k;
    public LocationAvatarView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView f10651m;
    public C162L n;
    public String o;
    public int p = -1;
    public final boolean q;
    public boolean r;
    public double s;

    /* renamed from: t, reason: collision with root package name */
    public double f10652t;
    public boolean u;
    public double v;
    public double w;
    public final Lazy x;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "LocationSendActivity";
    }

    public final PoiViewModel X3() {
        return (PoiViewModel) this.x.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.__res_0x7f01019e, R.anim.__res_0x7f0101a3);
    }

    @Override // X.AbstractActivityC207510161x, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public LocationSendActivity() {
        Lazy lazy = LocationSearchSettings.LIZ;
        this.q = ((Boolean) LocationSearchSettings.LIZ.getValue()).booleanValue();
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 331));
    }

    @Override // X.AbstractActivityC207510161x, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.loc2.LocationSendActivity", "com_ss_android_ugc_aweme_im_sdk_chat_location_LocationSendActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.cha.loc2.LocationSendActivity", "com_ss_android_ugc_aweme_im_sdk_chat_location_LocationSendActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void Y3(boolean z) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "location_card");
        if (z) {
            str = "search_poi";
        } else {
            str = "default_poi";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("choose_poi", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.location.LocationSendActivity", "com.ss.android.ugc.aweme.im.sdk.chat.location.LocationSendActivity", "mobChoosePoi", "(Z)V", "0");
    }

    @Override // X.AbstractActivityC207510161x, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        CharSequence text;
        String name = LocationSendActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1b87);
        SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-im_locate_search_poi_current_location");
        tokenCertWith.auth("wwac");
        instance.tryToLocate(tokenCertWith, new LocationCallback() { // from class: X.0lpP
            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(LocationResult locationResult) {
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
                LocationCallback.DefaultImpls.onLocationError(this, locationException);
            }
        });
        overridePendingTransition(R.anim.__res_0x7f0101a2, R.anim.__res_0x7f01019e);
        PoiServiceImpl.LLJJJJLIIL().LJJJJLI();
        this.f = getIntent().getStringExtra("conversation_id");
        this.g = getIntent().getStringExtra("avatar_url");
        this.h = (ImTextTitleBar) findViewById(R.id.k_h_res_0x7f0a4c96);
        this.i = (TextView) findViewById(R.id.k_y);
        this.k = (RecyclerView) findViewById(R.id.k___res_0x7f0a4c8d);
        this.j = (TextView) findViewById(R.id.k_e_res_0x7f0a4c93);
        if (IMFixTalkBackDetailPageSetting.LIZ()) {
            TextView textView = this.j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("编辑框");
            TextView textView2 = this.j;
            if (textView2 != null) {
                text = textView2.getText();
            } else {
                text = null;
            }
            sb.append((Object) text);
            C1435805cv.LIZIZ(textView, StringBuilderCache.release(sb));
        }
        this.l = (LocationAvatarView) findViewById(R.id.k_u);
        DmtStatusView dmtStatusView = (DmtStatusView) findViewById(R.id.k_b_res_0x7f0a4c90);
        this.f10651m = dmtStatusView;
        C162C.LIZ(dmtStatusView, X3());
        ImTextTitleBar imTextTitleBar = this.h;
        if (imTextTitleBar != null) {
            imTextTitleBar.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.1627
                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void R3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void S3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void T3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void U3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void V3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void W3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void X3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void Y3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZIZ() {
                    this.LIZ.finish();
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZ() {
                    final String str;
                    final HashMap map;
                    ImTextTitleBar imTextTitleBar2 = this.LIZ.h;
                    Intrinsics.checkNotNull(imTextTitleBar2);
                    if (!C1373505Ja.LIZIZ(imTextTitleBar2.getLeftView(), 500L)) {
                        final LocationSendActivity locationSendActivity = this.LIZ;
                        IMapStrategy iMapStrategy = locationSendActivity.d;
                        if (iMapStrategy != null) {
                            iMapStrategy.setMyLocationConfig(new MyLocationConfig(0, false, false, null, TuplesKt.to(Float.valueOf(0.5f), Float.valueOf(0.5f)), 0, 0, 0.0f, 60000L, null, false));
                        }
                        final PoiItem poiItemCl1 = locationSendActivity.X3().cl1();
                        if (poiItemCl1 != null && (str = locationSendActivity.f) != null) {
                            Serializable serializableExtra = locationSendActivity.getIntent().getSerializableExtra("send_msg_log_params");
                            if (!(serializableExtra instanceof HashMap) || (map = (HashMap) serializableExtra) == null) {
                                map = new HashMap();
                            }
                            map.put("content_source", "upload");
                            IMapStrategy iMapStrategy2 = locationSendActivity.d;
                            if (iMapStrategy2 != null) {
                                iMapStrategy2.getMapScreenShot(new OnMapScreenShotListener() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.location.LocationSendActivity$sendLocation$1
                                    @Override // com.bytedane.aweme.map.api.OnMapScreenShotListener
                                    public final void onMapScreenShot(Bitmap bitmap) {
                                        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                                        LocationSendActivity locationSendActivity2 = locationSendActivity;
                                        LocationAvatarView locationAvatarView = locationSendActivity2.l;
                                        if (locationAvatarView != null) {
                                            ALambdaS69S1300000_42 aLambdaS69S1300000_42 = new ALambdaS69S1300000_42(str, (String) locationSendActivity2, (LocationSendActivity) poiItemCl1, (PoiItem) map, (HashMap<String, String>) 1);
                                            locationAvatarView.LIZ();
                                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(locationAvatarView.getWidth(), locationAvatarView.getHeight(), Bitmap.Config.ARGB_8888);
                                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(locationAvatarView.getContext().getResources(), R.drawable.im_ic_location_marker_new);
                                            if (bitmapDecodeResource != null && !bitmapDecodeResource.isRecycled()) {
                                                canvas.drawBitmap(bitmapDecodeResource, locationAvatarView.c.getLeft(), locationAvatarView.c.getTop() - (bitmapDecodeResource.getHeight() / 4), (Paint) null);
                                                int iDip2px = CJPayBasicExtensionKt.dip2px(220.0f, locationAvatarView.getContext());
                                                int iDip2px2 = CJPayBasicExtensionKt.dip2px(115.0f, locationAvatarView.getContext());
                                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, (locationAvatarView.c.getRight() - (locationAvatarView.c.getWidth() / 2)) - (iDip2px / 2), locationAvatarView.c.getBottom() - ((iDip2px2 * 3) / 4), iDip2px, iDip2px2);
                                                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                                                aLambdaS69S1300000_42.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                                                return;
                                            }
                                            aLambdaS69S1300000_42.invoke(null);
                                        }
                                    }
                                });
                            }
                        }
                    }
                }
            });
        }
        MapContainerLayout mapContainerLayout = (MapContainerLayout) findViewById(R.id.k_5);
        if (this.q) {
            IMapStrategy iMapStrategy = this.d;
            if (iMapStrategy != null) {
                IMapStrategy.DefaultImpls.initWithGcj02$default(iMapStrategy, null, Float.valueOf(16.9f), null, "im", 5, null);
            }
        } else {
            IMapStrategy iMapStrategy2 = this.d;
            if (iMapStrategy2 != null) {
                IMapStrategy.DefaultImpls.init$default(iMapStrategy2, null, Float.valueOf(16.9f), null, "im", 5, null);
            }
        }
        IMapStrategy iMapStrategy3 = this.d;
        if (iMapStrategy3 != null) {
            Intrinsics.checkNotNull(mapContainerLayout);
            iMapStrategy3.attachToParentView(mapContainerLayout);
        }
        TextView textView3 = this.i;
        if (textView3 != null) {
            C1720800ulv.LIZIZ(textView3);
        }
        TextView textView4 = this.i;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS79S0100000_42(this, 32));
        }
        if (mapContainerLayout != null) {
            TimonTransmit.android_view_View_post(mapContainerLayout, new Runnable() { // from class: X.1624
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IMapStrategy iMapStrategy4 = this.a.d;
                    if (iMapStrategy4 != null) {
                        iMapStrategy4.setZoomControlsEnabled(false);
                    }
                    IMapStrategy iMapStrategy5 = this.a.d;
                    if (iMapStrategy5 != null) {
                        iMapStrategy5.setGestureScaleByMapCenter(true);
                    }
                    IMapStrategy iMapStrategy6 = this.a.d;
                    if (iMapStrategy6 != null) {
                        iMapStrategy6.setLogoBottomMargin(UExKt.LIZIZ(20));
                    }
                }
            });
        }
        this.n = new C162L(this, X3());
        RecyclerView recyclerView = this.k;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        }
        RecyclerView recyclerView2 = this.k;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.n);
        }
        LocationAvatarView locationAvatarView = this.l;
        if (locationAvatarView != null) {
            String str = this.g;
            locationAvatarView.e = str;
            ImFrescoHelper.LIZIZ(locationAvatarView.d, str, "LocationAvatarView");
        }
        TextView textView5 = this.j;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new DebounceOnClickListener() { // from class: X.1628
                {
                    super(500L);
                }

                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    LocationSendActivity locationSendActivity = this.a;
                    double d = locationSendActivity.s;
                    double d2 = locationSendActivity.f10652t;
                    boolean z = locationSendActivity.q;
                    String str2 = locationSendActivity.f;
                    Intent intent = new Intent(locationSendActivity, (Class<?>) PoiSearchActivity.class);
                    intent.putExtra("latitude", d);
                    intent.putExtra("longitude", d2);
                    intent.putExtra("with_gcj02", z);
                    intent.putExtra("conversation_id", str2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(locationSendActivity, intent, 1);
                }
            });
        }
        if (mapContainerLayout != null) {
            mapContainerLayout.a = new InterfaceC10701040i() { // from class: X.1629
                @Override // X.InterfaceC10701040i
                public final void LIZ() {
                    this.LIZ.r = true;
                }
            };
        }
        LocationAvatarView locationAvatarView2 = this.l;
        if (locationAvatarView2 != null) {
            locationAvatarView2.LIZ();
        }
        X3().j = Boolean.FALSE;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.im_ic_current_location);
        IMapStrategy iMapStrategy4 = this.d;
        if (iMapStrategy4 != null) {
            int iArgb = Color.argb(38, 254, 44, 85);
            boolean z = this.q;
            iMapStrategy4.setMyLocationConfig(new MyLocationConfig(1, true, true, bitmapDecodeResource, TuplesKt.to(Float.valueOf(0.5f), Float.valueOf(0.5f)), 0, iArgb, 0.0f, 60000L, new MyLocationChangeListener() { // from class: X.1626
                @Override // com.bytedane.aweme.map.api.data.MyLocationChangeListener
                public final void onMyLocationChange(SimpleLatLng newLocation) {
                    double[] dArrWgs84ToGcj02;
                    Intrinsics.checkNotNullParameter(newLocation, "newLocation");
                    double d = newLocation.lat;
                    if (d == 0.0d && newLocation.lng == 0.0d) {
                        LocationSendActivity locationSendActivity = this.LIZ;
                        locationSendActivity.u = true;
                        locationSendActivity.v = 39.904179d;
                        locationSendActivity.w = 116.407387d;
                        LocationAvatarView locationAvatarView3 = locationSendActivity.l;
                        if (locationAvatarView3 != null) {
                            locationAvatarView3.LIZ();
                        }
                        this.LIZ.X3().j = Boolean.FALSE;
                        this.LIZ.X3().dl1("", 39.904179d, 116.407387d, null);
                        LocationSendActivity locationSendActivity2 = this.LIZ;
                        if (locationSendActivity2.q) {
                            IMapStrategy iMapStrategy5 = locationSendActivity2.d;
                            if (iMapStrategy5 != null) {
                                IMapStrategy.DefaultImpls.moveCameraWithGcj02$default(iMapStrategy5, 39.904179d, 116.407387d, false, 4, null);
                            }
                        } else {
                            double[] dArrGcj02ToWGS84 = Coordinate.INSTANCE.gcj02ToWGS84(116.407387d, 39.904179d);
                            IMapStrategy iMapStrategy6 = this.LIZ.d;
                            if (iMapStrategy6 != null) {
                                iMapStrategy6.moveCamera(dArrGcj02ToWGS84[1], dArrGcj02ToWGS84[0], false);
                            }
                        }
                    } else {
                        LocationSendActivity locationSendActivity3 = this.LIZ;
                        locationSendActivity3.e = newLocation;
                        if (locationSendActivity3.q) {
                            dArrWgs84ToGcj02 = new double[]{newLocation.lng, d};
                        } else {
                            dArrWgs84ToGcj02 = Coordinate.INSTANCE.wgs84ToGcj02(newLocation.lng, d);
                        }
                        LocationSendActivity locationSendActivity4 = this.LIZ;
                        double d2 = dArrWgs84ToGcj02[1];
                        locationSendActivity4.s = d2;
                        double d3 = dArrWgs84ToGcj02[0];
                        locationSendActivity4.f10652t = d3;
                        locationSendActivity4.v = d2;
                        locationSendActivity4.w = d3;
                        LocationAvatarView locationAvatarView4 = locationSendActivity4.l;
                        if (locationAvatarView4 != null) {
                            if (locationAvatarView4.e != null) {
                                C1707880uR5.LIZLLL(locationAvatarView4.a);
                                C1707880uR5.LJFF(locationAvatarView4.b);
                                C1707880uR5.LJFF(locationAvatarView4.d);
                            } else {
                                locationAvatarView4.LIZ();
                            }
                        }
                        this.LIZ.X3().j = Boolean.TRUE;
                        PoiViewModel poiViewModelX3 = this.LIZ.X3();
                        LocationSendActivity locationSendActivity5 = this.LIZ;
                        poiViewModelX3.dl1("", locationSendActivity5.v, locationSendActivity5.w, null);
                    }
                    LocationSendActivity locationSendActivity6 = this.LIZ;
                    IMapStrategy iMapStrategy7 = locationSendActivity6.d;
                    if (iMapStrategy7 != null) {
                        iMapStrategy7.addCameraChangeListener(new CameraChangeListener() { // from class: X.1625
                            public final boolean LIZ;

                            @Override // com.bytedane.aweme.map.api.service.CameraChangeListener
                            public final void onZoom(float f) {
                            }

                            @Override // com.bytedane.aweme.map.api.service.CameraChangeListener
                            public final void onZoomFinish(float f) {
                            }

                            @Override // com.bytedane.aweme.map.api.service.CameraChangeListener
                            public final boolean getWithGcj02() {
                                return this.LIZ;
                            }

                            {
                                this.LIZ = this.LIZIZ.q;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
                            @Override // com.bytedane.aweme.map.api.service.CameraChangeListener
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onMove(com.bytedane.aweme.map.api.data.SimpleLatLng r4) {
                                /*
                                    r3 = this;
                                    java.lang.String r0 = "center"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                                    com.ss.android.ugc.aweme.im.sdk.chat.location.LocationSendActivity r2 = r3.LIZIZ
                                    com.bytedane.aweme.map.api.data.SimpleLatLng r1 = r2.e
                                    if (r1 == 0) goto L5f
                                    boolean r0 = r3.LIZ
                                    if (r0 == 0) goto L51
                                    com.bytedane.aweme.map.api.service.IMapStrategy r0 = r2.d
                                    if (r0 == 0) goto L5f
                                    float r0 = r0.calculateLineDistanceWithGcj02(r1, r4)
                                    int r0 = (int) r0
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                L1c:
                                    if (r0 == 0) goto L5f
                                    int r1 = r0.intValue()
                                    r0 = 10
                                    if (r1 >= r0) goto L5f
                                    r2 = 1
                                    com.ss.android.ugc.aweme.im.sdk.chat.location.LocationSendActivity r0 = r3.LIZIZ
                                    com.ss.android.ugc.aweme.im.sdk.chat.location.view.LocationAvatarView r1 = r0.l
                                    if (r1 == 0) goto L40
                                    java.lang.String r0 = r1.e
                                    if (r0 == 0) goto L4d
                                    android.widget.ImageView r0 = r1.a
                                    X.C1707880uR5.LIZLLL(r0)
                                    android.widget.ImageView r0 = r1.b
                                    X.C1707880uR5.LJFF(r0)
                                    com.ss.android.ugc.aweme.base.ui.AvatarImageView r0 = r1.d
                                    X.C1707880uR5.LJFF(r0)
                                L40:
                                    com.ss.android.ugc.aweme.im.sdk.chat.location.LocationSendActivity r0 = r3.LIZIZ
                                    com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiViewModel r1 = r0.X3()
                                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
                                    r1.j = r0
                                    return
                                L4d:
                                    r1.LIZ()
                                    goto L40
                                L51:
                                    com.bytedane.aweme.map.api.service.IMapStrategy r0 = r2.d
                                    if (r0 == 0) goto L5f
                                    float r0 = r0.calculateLineDistance(r1, r4)
                                    int r0 = (int) r0
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                    goto L1c
                                L5f:
                                    r2 = 0
                                    com.ss.android.ugc.aweme.im.sdk.chat.location.LocationSendActivity r0 = r3.LIZIZ
                                    com.ss.android.ugc.aweme.im.sdk.chat.location.view.LocationAvatarView r0 = r0.l
                                    if (r0 == 0) goto L40
                                    r0.LIZ()
                                    goto L40
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1625.onMove(com.bytedane.aweme.map.api.data.SimpleLatLng):void");
                            }

                            @Override // com.bytedane.aweme.map.api.service.CameraChangeListener
                            public final void onMoveFinish(SimpleLatLng center) {
                                Intrinsics.checkNotNullParameter(center, "center");
                                double[] dArrWgs84ToGcj022 = Coordinate.INSTANCE.wgs84ToGcj02(center.lng, center.lat);
                                LocationSendActivity locationSendActivity7 = this.LIZIZ;
                                locationSendActivity7.v = dArrWgs84ToGcj022[1];
                                locationSendActivity7.w = dArrWgs84ToGcj022[0];
                                if (!locationSendActivity7.r) {
                                    return;
                                }
                                IMLog.LIZIZ("im_share_location", "onMoveFinish ");
                                LocationSendActivity locationSendActivity8 = this.LIZIZ;
                                if (!locationSendActivity8.u && (locationSendActivity8.s == 0.0d || locationSendActivity8.f10652t == 0.0d)) {
                                    return;
                                }
                                PoiViewModel poiViewModelX32 = locationSendActivity8.X3();
                                poiViewModelX32.getClass();
                                if (!Intrinsics.areEqual(poiViewModelX32.l, "search")) {
                                    poiViewModelX32.l = "map";
                                }
                                locationSendActivity8.X3().dl1("", locationSendActivity8.v, locationSendActivity8.w, null);
                            }
                        });
                    }
                }
            }, z));
        }
        X3().c.observe(this, new AObjectS179S0100000_42(this, 90));
        X3().d.observe(this, new AObjectS179S0100000_42(this, 91));
        X3().f.observe(this, new AObjectS179S0100000_42(this, 92));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LocationSendActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        PoiItem poiItem;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("LocationSendActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == 1 && intent != null && (poiItem = (PoiItem) intent.getParcelableExtra("target_poi_info")) != null) {
            int intExtra = intent.getIntExtra("target_poi_index", -1);
            this.o = intent.getStringExtra("search_key_word");
            this.p = intent.getIntExtra("click_item_distance_in_search_order", -1);
            X3().f10654m = intExtra;
            PoiViewModel poiViewModelX3 = X3();
            poiViewModelX3.getClass();
            if (!Intrinsics.areEqual(poiViewModelX3.l, "search")) {
                poiViewModelX3.l = "search";
            }
            this.r = false;
            if (this.q) {
                IMapStrategy iMapStrategy = this.d;
                if (iMapStrategy != null) {
                    iMapStrategy.moveCameraWithGcj02(poiItem.c, poiItem.d, true);
                }
                X3().dl1("", poiItem.c, poiItem.d, poiItem);
            } else {
                IMapStrategy iMapStrategy2 = this.d;
                if (iMapStrategy2 != null) {
                    iMapStrategy2.moveCamera(poiItem.c, poiItem.d, true);
                }
                double[] dArrWgs84ToGcj02 = Coordinate.INSTANCE.wgs84ToGcj02(poiItem.d, poiItem.c);
                X3().dl1("", dArrWgs84ToGcj02[1], dArrWgs84ToGcj02[0], poiItem);
            }
            Y3(true);
        }
        SceneContextTracker.pop(zPush);
    }
}
