package com.bytedance.ies.ugc.aweme;

import X.C1912440zl1;
import X.C1913800znD;
import X.C1916670zrq;
import X.InterfaceC1905930zaW;
import X.InterfaceC1909750zgg;
import X.InterfaceC1911280zj9;
import X.InterfaceC1912230zkg;
import X.InterfaceC1912460zl3;
import X.InterfaceC1913850znI;
import X.InterfaceC1915970zqi;
import X.InterfaceC1916270zrC;
import X.InterfaceC2262508my;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.dito.AwemeDitoLog;
import com.bytedance.ies.ugc.aweme.dito.AwemeDitoReporter;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.boot.DitoInitTask;
import com.bytedance.ies.ugc.aweme.dito.config.AwemeDitoSetting;
import com.bytedance.ies.ugc.aweme.dito.config.AwemeDitoSettings;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.request.ChunkHandler;
import com.bytedance.ies.ugc.aweme.dito.ui.AwemeDitoPresetSizeCacheConfig;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LaunchABCallOpt;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class AwemeDitoContentProvider extends ContentProvider {
    public static final C1913800znD Companion = new Object() { // from class: X.0znD
    };
    public final Lazy ditoSettingsProvider$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(112));
    public final Lazy ditoDataTrace$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(108));
    public final Lazy ditoPerformanceConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(111));
    public final Lazy ditoAwemeUIConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(106));
    public final Lazy ditoAwemeViewDelegate$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(107));
    public final Lazy ditoExceptionConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(109));
    public final Lazy ditoLoadStrategyConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(110));
    public final Lazy ditoTopModelConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(113));
    public final Lazy chunkDispatchConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(105));

    public int com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    public String com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider__getType$___twin___(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public Uri com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public Cursor com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public int com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public final InterfaceC1905930zaW getChunkDispatchConfig() {
        return (InterfaceC1905930zaW) this.chunkDispatchConfig$delegate.getValue();
    }

    public final InterfaceC2262508my getDitoAwemeUIConfig() {
        return (InterfaceC2262508my) this.ditoAwemeUIConfig$delegate.getValue();
    }

    public final InterfaceC1913850znI getDitoAwemeViewDelegate() {
        return (InterfaceC1913850znI) this.ditoAwemeViewDelegate$delegate.getValue();
    }

    public final InterfaceC1916270zrC getDitoDataTrace() {
        return (InterfaceC1916270zrC) this.ditoDataTrace$delegate.getValue();
    }

    public final InterfaceC1912230zkg getDitoExceptionConfig() {
        return (InterfaceC1912230zkg) this.ditoExceptionConfig$delegate.getValue();
    }

    public final InterfaceC1909750zgg getDitoLoadStrategyConfig() {
        return (InterfaceC1909750zgg) this.ditoLoadStrategyConfig$delegate.getValue();
    }

    public final InterfaceC1915970zqi getDitoPerformanceConfig() {
        return (InterfaceC1915970zqi) this.ditoPerformanceConfig$delegate.getValue();
    }

    public final InterfaceC1912460zl3 getDitoSettingsProvider() {
        return (InterfaceC1912460zl3) this.ditoSettingsProvider$delegate.getValue();
    }

    public final InterfaceC1911280zj9 getDitoTopModelConfig() {
        return (InterfaceC1911280zj9) this.ditoTopModelConfig$delegate.getValue();
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        try {
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add((LegoTask) new DitoInitTask());
            transaction.commit();
            Dito dito = Dito.LIZ;
            C1912440zl1 c1912440zl1 = new C1912440zl1() { // from class: X.0zn7
                @Override // X.C1912440zl1
                public final <T> T LIZ(Class<T> clazz) {
                    T t2;
                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                    if (Intrinsics.areEqual(clazz, InterfaceC1916680zrr.class)) {
                        t2 = (T) AwemeDitoLog.LIZ;
                    } else if (Intrinsics.areEqual(clazz, InterfaceC2262508my.class)) {
                        t2 = (T) this.LIZ.getDitoAwemeUIConfig();
                    } else if (Intrinsics.areEqual(clazz, InterfaceC1913850znI.class)) {
                        t2 = (T) this.LIZ.getDitoAwemeViewDelegate();
                    } else if (Intrinsics.areEqual(clazz, AbstractC1913480zmh.class)) {
                        t2 = (T) AwemeDitoReporter.LIZ;
                    } else if (Intrinsics.areEqual(clazz, InterfaceC1912230zkg.class)) {
                        t2 = (T) this.LIZ.getDitoExceptionConfig();
                    } else if (Intrinsics.areEqual(clazz, C16JK.class)) {
                        t2 = (T) new C16JK() { // from class: X.16JJ
                            @Override // X.C16JK
                            public final void LIZ(Context context, String schema, C16JI c16ji, final InterfaceC2405311Iz8 interfaceC2405311Iz8) {
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(schema, "schema");
                                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, schema);
                                smartRouteBuildRoute.withAnimation(c16ji.LIZ, c16ji.LIZIZ);
                                Bundle bundle = c16ji.LIZJ;
                                if (bundle != null) {
                                    smartRouteBuildRoute.withParam(bundle);
                                }
                                if (interfaceC2405311Iz8 != null) {
                                    smartRouteBuildRoute.withCallback(new OpenResultCallback() { // from class: X.1Iz7
                                        @Override // com.bytedance.router.OpenResultCallback
                                        public final void onSuccess() {
                                            interfaceC2405311Iz8.onSuccess();
                                        }

                                        @Override // com.bytedance.router.OpenResultCallback
                                        public final void onActionResult(Object obj) {
                                            interfaceC2405311Iz8.onActionResult(obj);
                                        }

                                        @Override // com.bytedance.router.OpenResultCallback
                                        public final void onIntercept(String str) {
                                            interfaceC2405311Iz8.LIZIZ();
                                        }

                                        @Override // com.bytedance.router.OpenResultCallback
                                        public final void onMatched(String str) {
                                            interfaceC2405311Iz8.LIZ();
                                        }

                                        @Override // com.bytedance.router.OpenResultCallback
                                        public final void onMissed(String str) {
                                            interfaceC2405311Iz8.onMissed(str);
                                        }

                                        @Override // com.bytedance.router.OpenResultCallback
                                        public final void onFail(String str, String str2) {
                                            interfaceC2405311Iz8.onFail(str, str2);
                                        }
                                    });
                                    smartRouteBuildRoute.open();
                                } else {
                                    smartRouteBuildRoute.open();
                                }
                            }
                        };
                    } else if (Intrinsics.areEqual(clazz, InterfaceC1916270zrC.class)) {
                        t2 = (T) this.LIZ.getDitoDataTrace();
                    } else if (Intrinsics.areEqual(clazz, InterfaceC1908650zeu.class)) {
                        t2 = (T) new InterfaceC1908650zeu() { // from class: X.0zmV
                            public static C1913380zmX LJI(DitoViewModel ditoViewModel) {
                                Map<String, C1913380zmX> ditoRecoveryConfig = AwemeDitoSettings.LIZ().getDitoRecoveryConfig();
                                if (ditoRecoveryConfig != null) {
                                    return ditoRecoveryConfig.get(ditoViewModel.d);
                                }
                                return null;
                            }

                            @Override // X.InterfaceC1908650zeu
                            public final boolean LIZIZ(DitoViewModel ditoViewModel) {
                                Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
                                C1913390zmY c1913390zmYLJFF = LJFF(ditoViewModel);
                                if (c1913390zmYLJFF == null || !Intrinsics.areEqual(c1913390zmYLJFF.LIZ(), Boolean.TRUE)) {
                                    return false;
                                }
                                LIZ(ditoViewModel);
                                return true;
                            }

                            public static ViewGroup LJ(DitoViewModel ditoViewModel) {
                                int i = ditoViewModel.a.ZV().LJ.LIZ;
                                if (i != 0) {
                                    if (i != 1) {
                                        if (i != 2) {
                                            return null;
                                        }
                                    } else {
                                        return ditoViewModel.a.gW();
                                    }
                                }
                                return ditoViewModel.a.gW();
                            }

                            public static C1913390zmY LJFF(DitoViewModel ditoViewModel) {
                                Map<String, C1913390zmY> ditoPageRecoveryConfig;
                                DitoPageInfo pageInfo;
                                C1913390zmY disasterRecoveryConfig;
                                DitoPage ditoPage = ditoViewModel.x;
                                if (ditoPage == null || (pageInfo = ditoPage.getPageInfo()) == null || (disasterRecoveryConfig = pageInfo.getDisasterRecoveryConfig()) == null) {
                                    AwemeDitoSetting awemeDitoSetting = AwemeDitoSettings.LIZ;
                                    String str = ditoViewModel.d;
                                    if (str != null && (ditoPageRecoveryConfig = AwemeDitoSettings.LIZ().getDitoPageRecoveryConfig()) != null) {
                                        return ditoPageRecoveryConfig.get(str);
                                    }
                                    return null;
                                }
                                return disasterRecoveryConfig;
                            }

                            @Override // X.InterfaceC1908650zeu
                            public final boolean LIZ(DitoViewModel ditoViewModel) {
                                C1913390zmY c1913390zmYLJFF;
                                String strLIZIZ;
                                Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
                                if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext()) || (c1913390zmYLJFF = LJFF(ditoViewModel)) == null || (strLIZIZ = c1913390zmYLJFF.LIZIZ()) == null) {
                                    return false;
                                }
                                return LIZLLL(ditoViewModel, strLIZIZ);
                            }

                            public static boolean LIZLLL(DitoViewModel ditoViewModel, String str) {
                                C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("downgrade by h5, originalH5Url ");
                                sb.append(str);
                                c1916670zrq.i("PageRecovery", StringBuilderCache.release(sb));
                                if (str.length() == 0) {
                                    return false;
                                }
                                String strTW = ditoViewModel.a.tW(str);
                                ViewGroup viewGroupLJ = LJ(ditoViewModel);
                                if (viewGroupLJ == null) {
                                    return false;
                                }
                                try {
                                    Context context = viewGroupLJ.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    BulletContainerView bulletContainerView = new BulletContainerView(context, null, 0);
                                    viewGroupLJ.addView(bulletContainerView, new ViewGroup.LayoutParams(-1, -1));
                                    bulletContainerView.setBackgroundColor(-1);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("final h5 url ");
                                    sb2.append(strTW);
                                    c1916670zrq.i("PageRecovery", StringBuilderCache.release(sb2));
                                    Uri uri = Uri.parse(strTW);
                                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                    bulletContainerView.loadUri(uri, null, null);
                                    return true;
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.rec40.pag10", "dow2bh5", "java/lang/Throwable", ProfileManager.VERSION);
                                    C1916670zrq c1916670zrq2 = C1916670zrq.LIZ;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("failed to downgrade by h5 ");
                                    sb3.append(th.getMessage());
                                    c1916670zrq2.e("PageRecovery", StringBuilderCache.release(sb3));
                                    return false;
                                }
                            }

                            @Override // X.InterfaceC1908650zeu
                            public final boolean LIZJ(DitoViewModel ditoViewModel, boolean z, Throwable throwable) throws Throwable {
                                int iIntValue;
                                C1913380zmX c1913380zmXLJI;
                                C1913380zmX c1913380zmXLJI2;
                                String strLIZJ;
                                Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                                int statusCode = ObjectExtKt.getStatusCode(-1, throwable);
                                if (statusCode != 429 && statusCode != 503) {
                                    if (statusCode != 555) {
                                        if (statusCode != 556 || !z || (c1913380zmXLJI2 = LJI(ditoViewModel)) == null) {
                                            return false;
                                        }
                                        LJII("3", "556", c1913380zmXLJI2, ditoViewModel);
                                        String strLIZLLL = c1913380zmXLJI2.LIZLLL();
                                        if (strLIZLLL == null || (strLIZJ = c1913380zmXLJI2.LIZJ()) == null) {
                                            return false;
                                        }
                                        C1916670zrq.LIZ.i("PageRecovery", "downgrade by statusView");
                                        ViewGroup viewGroupLJ = LJ(ditoViewModel);
                                        if (viewGroupLJ == null) {
                                            return false;
                                        }
                                        Context context = viewGroupLJ.getContext();
                                        LinearLayout linearLayout = new LinearLayout(context);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -1));
                                        linearLayout.setGravity(80);
                                        linearLayout.setOrientation(1);
                                        linearLayout.setBackgroundColor(-1);
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d28e4, viewGroupLJ, false);
                                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new FrameLayout.LayoutParams(-1, -1));
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_empty);
                                        Intrinsics.checkNotNull(context);
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(C12ZW.LIZJ(context, R.drawable.__res_0x7f0840bf));
                                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
                                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                                        textView.setText(strLIZLLL);
                                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_desc);
                                        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
                                        textView2.setText(strLIZJ);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.x73).setVisibility(8);
                                        linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                        viewGroupLJ.addView(linearLayout, new ViewGroup.LayoutParams(-1, -1));
                                        return true;
                                    }
                                    if (!z || (c1913380zmXLJI = LJI(ditoViewModel)) == null) {
                                        return false;
                                    }
                                    LJII("2", "555", c1913380zmXLJI, ditoViewModel);
                                    String strLIZIZ = c1913380zmXLJI.LIZIZ();
                                    if (strLIZIZ == null) {
                                        return false;
                                    }
                                    return LIZLLL(ditoViewModel, strLIZIZ);
                                }
                                Integer num = (Integer) ditoViewModel.z.get("downgrade_request_count");
                                if (num != null) {
                                    iIntValue = num.intValue();
                                    if (iIntValue > 1) {
                                        return false;
                                    }
                                } else {
                                    iIntValue = 0;
                                }
                                C1913380zmX c1913380zmXLJI3 = LJI(ditoViewModel);
                                if (c1913380zmXLJI3 == null) {
                                    return false;
                                }
                                LJII(ProfileManager.VERSION, "503", c1913380zmXLJI3, ditoViewModel);
                                String strLIZ = c1913380zmXLJI3.LIZ();
                                if (strLIZ == null || strLIZ.length() == 0) {
                                    return false;
                                }
                                ditoViewModel.z.put("downgrade_request_count", Integer.valueOf(iIntValue + 1));
                                return ditoViewModel.a.EV(strLIZ);
                            }

                            public static void LJII(String str, String str2, C1913380zmX c1913380zmX, DitoViewModel ditoViewModel) {
                                C1002310c54.LIZJ("dito_recovery_backup", MapsKt__MapsKt.mapOf(TuplesKt.to("type", str), TuplesKt.to("status_code", str2), TuplesKt.to(Scene.SCENE_SERVICE, ditoViewModel.d), TuplesKt.to("static_schema_title", c1913380zmX.LIZLLL()), TuplesKt.to("biz_code", DitoExtUtilsKt.LJ(ditoViewModel))));
                            }
                        };
                    } else {
                        if (Intrinsics.areEqual(clazz, Gson.class)) {
                            GsonProvider gsonProviderLIZIZ = GsonHolder.LIZIZ();
                            if (gsonProviderLIZIZ != null) {
                                t2 = (T) gsonProviderLIZIZ.getGson();
                            }
                            return null;
                        }
                        if (Intrinsics.areEqual(clazz, ChunkHandler.class)) {
                            t2 = (T) C1913810znE.LIZIZ;
                        } else if (Intrinsics.areEqual(clazz, C1293730jf6.class)) {
                            t2 = (T) C1293730jf6.LIZ;
                        } else if (Intrinsics.areEqual(clazz, InterfaceC1910110zhG.class)) {
                            t2 = (T) new InterfaceC1910110zhG() { // from class: X.0zju
                                @Override // X.InterfaceC1910110zhG
                                public final Bitmap LIZ(String str) {
                                    if (str != null && str.length() != 0) {
                                        return Lighten.LIZ().LIZJ(Uri.parse(str));
                                    }
                                    return null;
                                }

                                @Override // X.InterfaceC1910110zhG
                                public final void LIZIZ(String str, Context context, final InterfaceC1911780zjx callback) {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    Intrinsics.checkNotNullParameter(callback, "callback");
                                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
                                    lightenImageRequestBuilderLoad.with(context);
                                    lightenImageRequestBuilderLoad.callerId("dito");
                                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                                    lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0zjw
                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onCompleted(Bitmap bitmap) {
                                            callback.onCompleted(bitmap);
                                        }

                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onFailed(Throwable th) {
                                            callback.onFail();
                                        }
                                    });
                                }
                            };
                        } else if (Intrinsics.areEqual(clazz, InterfaceC1912460zl3.class)) {
                            t2 = (T) this.LIZ.getDitoSettingsProvider();
                        } else if (Intrinsics.areEqual(clazz, InterfaceC1915970zqi.class)) {
                            t2 = (T) this.LIZ.getDitoPerformanceConfig();
                        } else if (Intrinsics.areEqual(clazz, InterfaceC1910650zi8.class)) {
                            t2 = (T) new InterfaceC1910650zi8() { // from class: X.0zn8
                                @Override // X.InterfaceC1910650zi8
                                public final C1913760zn9 LIZ(String str) {
                                    Keva repo = Keva.getRepo(str);
                                    Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
                                    return new C1913760zn9(repo);
                                }
                            };
                        } else if (Intrinsics.areEqual(clazz, InterfaceC1910600zi3.class)) {
                            t2 = (T) AwemeDitoPresetSizeCacheConfig.LIZ;
                        } else if (Intrinsics.areEqual(clazz, InterfaceC1909750zgg.class)) {
                            t2 = (T) this.LIZ.getDitoLoadStrategyConfig();
                        } else if (Intrinsics.areEqual(clazz, InterfaceC1911280zj9.class)) {
                            t2 = (T) this.LIZ.getDitoTopModelConfig();
                        } else if (Intrinsics.areEqual(clazz, InterfaceC1905930zaW.class)) {
                            t2 = (T) this.LIZ.getChunkDispatchConfig();
                        } else {
                            t2 = (T) super.LIZ(clazz);
                        }
                    }
                    if (t2 != null) {
                        return t2;
                    }
                    return null;
                }
            };
            if (Dito.LIZLLL) {
                synchronized (dito) {
                    if (Dito.LIZLLL) {
                        Dito.LJ = c1912440zl1;
                        Dito.LIZLLL = false;
                    }
                }
            }
            if (!AppContextManager.INSTANCE.isLegou() && !LaunchABCallOpt.LIZ()) {
                C1916670zrq.LIZ.d("DitoContentProvider", "AwemeDitoContentProvider init");
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.awe127", "oc", "java/lang/Exception", ProfileManager.VERSION);
            C1916670zrq.LIZ.e("DitoContentProvider", "AwemeDitoContentProvider init error:" + e);
            return false;
        }
    }

    public static String com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(AwemeDitoContentProvider awemeDitoContentProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, awemeDitoContentProvider.getClass().getCanonicalName());
        return awemeDitoContentProvider.com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider__getType$___twin___(uri);
    }

    public static Uri com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(AwemeDitoContentProvider awemeDitoContentProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, awemeDitoContentProvider.getClass().getCanonicalName());
        return awemeDitoContentProvider.com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(AwemeDitoContentProvider awemeDitoContentProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, awemeDitoContentProvider.getClass().getCanonicalName());
        return awemeDitoContentProvider.com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(AwemeDitoContentProvider awemeDitoContentProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, awemeDitoContentProvider.getClass().getCanonicalName());
        return awemeDitoContentProvider.com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(AwemeDitoContentProvider awemeDitoContentProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, awemeDitoContentProvider.getClass().getCanonicalName());
        return awemeDitoContentProvider.com_bytedance_ies_ugc_aweme_AwemeDitoContentProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
