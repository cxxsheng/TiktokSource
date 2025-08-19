package com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp;

import O.O;
import X.AbstractC849680XEt;
import X.C0XD3;
import X.C0XD4;
import X.C0XG0;
import X.C0XGO;
import X.C0XGQ;
import X.C0XGR;
import X.C0XGS;
import X.C0XGT;
import X.C0XGU;
import X.C0XGV;
import X.C0XOV;
import X.C1258404pP;
import X.C19868312hi;
import X.C1BQX;
import X.C829420WYv;
import X.C829490WZc;
import X.C830190Wak;
import X.C830220Wan;
import X.C849740XEz;
import X.C849800XFf;
import X.C849860XFl;
import X.InterfaceC1146810fq8;
import X.InterfaceC21628319du;
import X.InterfaceC829820Wa9;
import X.InterfaceC849650XEq;
import X.InterpolatorC849690XEu;
import Y.ACallableS407S0100000_20;
import Y.AConsumerS107S0100000_20;
import Y.AConsumerS32S0110000_20;
import Y.AObjectS158S0100000_20;
import Y.AUListenerS218S0200000_20;
import android.animation.ValueAnimator;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.MiniAppLaunchSpUtil;
import com.ss.android.ugc.aweme.miniapp_api.experiment.BdpRecentlyUseMiniAppChangeAnimation;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppPlatformService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeService;
import com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType;
import com.ss.android.ugc.aweme.miniapp_distribute.service.IMiniAppDistributeService;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppPlatformServiceImpl;
import com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment.SideBarMiniAppOrGameOptAB;
import com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment.SidebarMiniAppPreloadAB;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener;
import com.ss.android.ugc.aweme.sidebar.utils.HomeSideBarImgHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS30S0010000_20;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class RecentlyUseAppsComponent extends AbstractC849680XEt<C0XGS> {
    public static final AtomicBoolean b1 = new AtomicBoolean(false);
    public static final AtomicBoolean g1 = new AtomicBoolean(false);
    public int A;
    public int B;
    public int C;
    public boolean D;
    public String E;
    public DuxTextView F;
    public ViewStub G;
    public DuxTextView H;
    public final Lazy H0;
    public FrameLayout I;

    /* renamed from: J, reason: collision with root package name */
    public ViewPager2 f11259J;
    public h K;
    public InterfaceC849650XEq<C829490WZc> L;
    public AsyncListDiffer<C0XGO> L0;
    public C849740XEz M;
    public TransmitHandler N;

    /* renamed from: O, reason: collision with root package name */
    public final C0XGQ f11260O;
    public C0XGV P;
    public final Lazy P0;
    public C830220Wan Q;
    public long R;
    public long S;
    public boolean T;
    public int U;
    public int V;
    public boolean V0;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public volatile boolean f11261X;

    /* renamed from: Y, reason: collision with root package name */
    public volatile boolean f11262Y;
    public AsyncListDiffer<C0XGS> Z;
    public Triple<String, ? extends IHomePageBubbleListener, String> x;
    public boolean y;
    public int z;

    public static final class a {
    }

    public static final class l implements com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.a {
        public final /* synthetic */ C849740XEz LIZ;
        public final /* synthetic */ RecentlyUseAppsComponent LIZIZ;

        @Override // com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.a
        public final RecentlyUseAppsComponent getLifeCycleOwner() {
            return this.LIZIZ;
        }

        @Override // com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.a
        public final C849860XFl LIZ() {
            return this.LIZIZ.a;
        }

        @Override // com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.a
        public final int LIZIZ() {
            return this.LIZIZ.z;
        }

        @Override // com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.a
        public final void LIZJ(View item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.LIZIZ.LJJLIIIJJI(item, "sidebar_card");
        }

        @Override // com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.a
        public final void LJ(C0XGS data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.LIZIZ.LJJLIIIJJIZ(data);
        }

        @Override // com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.a
        public final void LIZLLL(C0XGS c0xgs) {
            String string;
            String strOptString;
            String strLIZIZ;
            String str;
            String enterFrom;
            String enterMethod;
            String strLJJIIJZLJL;
            String aid;
            String strLJI;
            String strLJIIL;
            String str2;
            Aweme selectedAwemeInCurTab;
            String enterFrom2;
            String enterMethod2;
            String strLJJIIJZLJL2;
            String aid2;
            String strLJI2;
            String strLJIIL2;
            String strLIZIZ2;
            String schema;
            Aweme selectedAwemeInCurTab2;
            CharSequence text;
            String strLIZ;
            C0XGS c0xgs2;
            if (c0xgs != null) {
                C849740XEz c849740XEz = this.LIZ;
                RecentlyUseAppsComponent recentlyUseAppsComponent = this.LIZIZ;
                List<?> list = c849740XEz.a;
                Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
                Iterator<?> it = list.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        String strLIZ2 = c0xgs.LIZ();
                        if ((next instanceof C0XGS) && (c0xgs2 = (C0XGS) next) != null) {
                            strLIZ = c0xgs2.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        if (Intrinsics.areEqual(strLIZ2, strLIZ)) {
                            if (i >= 0) {
                                i++;
                            }
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
                C0XD3 c0xd3 = new C0XD3();
                c0xd3.LIZIZ(recentlyUseAppsComponent.a.LIZJ);
                c0xd3.LJ(c0xgs.LJIIIIZZ());
                DuxTextView duxTextView = recentlyUseAppsComponent.F;
                String str3 = "";
                if (duxTextView == null || (text = duxTextView.getText()) == null || (string = text.toString()) == null) {
                    string = "";
                }
                c0xd3.LIZIZ = string;
                String strLIZ3 = c0xgs.LIZ();
                if (strLIZ3 == null) {
                    strLIZ3 = "";
                }
                c0xd3.LIZLLL = strLIZ3;
                C0XD4 c0xd4LIZ = c0xd3.LIZ();
                int iLJIIIZ = c0xgs.LJIIIZ();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("click_index", String.valueOf(i));
                linkedHashMap.put("click_type", String.valueOf(iLJIIIZ));
                homeSideBarServiceProxy.mobSideBarCellClick(c0xd4LIZ, false, null, linkedHashMap);
                try {
                    String strLJFF = c0xgs.LJFF();
                    if (strLJFF == null) {
                        strLJFF = "";
                    }
                    strOptString = new JSONObject(strLJFF).optString("type", "");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.si.rec10.RecentlyUseAppsComponent$registerViewBinder$1", "ocl", "java/lang/Exception", ProfileManager.VERSION);
                    strOptString = "";
                }
                if (c0xgs.LJIIIZ() == -3) {
                    String strLIZ4 = c0xgs.LIZ();
                    if (strLIZ4 == null) {
                        strLIZ4 = "";
                    }
                    String strLIZIZ3 = c0xgs.LIZIZ();
                    if (strLIZIZ3 == null) {
                        strLIZIZ3 = "";
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("params_for_special", "hamlet");
                    eventMapBuilderNewBuilder.appendParam("world_id", strLIZ4);
                    eventMapBuilderNewBuilder.appendParam("world_name", strLIZIZ3);
                    eventMapBuilderNewBuilder.appendParam("track_from", "sidebar_entry");
                    eventMapBuilderNewBuilder.appendParam("track_detail", "homepage");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("hamlet_world_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.SideBarEventReport", "com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.SideBarEventReport", "hamletClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                } else {
                    String strLIZ5 = c0xgs.LIZ();
                    if (strLIZ5 == null) {
                        strLIZ5 = "";
                    }
                    String strLIZIZ4 = c0xgs.LIZIZ();
                    if (strLIZIZ4 == null) {
                        strLIZIZ4 = "";
                    }
                    int iLJIIIZ2 = c0xgs.LJIIIZ();
                    String strLJII = c0xgs.LJII();
                    if (strLJII == null) {
                        strLJII = "";
                    }
                    C0XGV c0xgv = recentlyUseAppsComponent.P;
                    if (c0xgv == null || (strLIZIZ = c0xgv.LIZIZ()) == null) {
                        strLIZIZ = "";
                    }
                    String strLIZJ = c0xgs.LIZJ();
                    String strLJ = c0xgs.LJ();
                    EzHomePage ezHomePage = EzHomePage.INSTANCE;
                    InterfaceC829820Wa9 homeSideBarAbility = ezHomePage.getHomeSideBarAbility();
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    if (iLJIIIZ2 != -2) {
                        if (iLJIIIZ2 != 1 && iLJIIIZ2 == 2) {
                            str = "micro_game";
                        } else {
                            str = "micro_app";
                        }
                    } else {
                        str = "cloud_game";
                    }
                    eventMapBuilderNewBuilder2.appendParam("_param_for_special", str);
                    eventMapBuilderNewBuilder2.appendParam("mp_id", strLIZ5);
                    eventMapBuilderNewBuilder2.appendParam("mp_name", strLIZIZ4);
                    eventMapBuilderNewBuilder2.appendParam("game_type", "micro_game");
                    eventMapBuilderNewBuilder2.appendParam("entrance_form", "solid_entrance");
                    eventMapBuilderNewBuilder2.appendParam("enter_from_merge", com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.q.LIZ());
                    eventMapBuilderNewBuilder2.appendParam("enter_position", "sidebar_card");
                    eventMapBuilderNewBuilder2.appendParam(Scene.SCENE_SERVICE, MicroConstants.Scene.HOMEPAGE);
                    eventMapBuilderNewBuilder2.appendParam("launch_from", com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.q.LIZ());
                    eventMapBuilderNewBuilder2.appendParam("location", "sidebar_card");
                    eventMapBuilderNewBuilder2.appendParam("mp_recommend", strLJII);
                    if (homeSideBarAbility == null || (enterFrom = homeSideBarAbility.getEnterFrom()) == null) {
                        enterFrom = "";
                    }
                    eventMapBuilderNewBuilder2.appendParam("homepage_enter_from", enterFrom);
                    if (homeSideBarAbility == null || (enterMethod = homeSideBarAbility.getEnterMethod()) == null) {
                        enterMethod = "";
                    }
                    eventMapBuilderNewBuilder2.appendParam("homepage_enter_method", enterMethod);
                    if (homeSideBarAbility == null || (strLJJIIJZLJL = homeSideBarAbility.LJJIIJZLJL()) == null) {
                        strLJJIIJZLJL = "";
                    }
                    eventMapBuilderNewBuilder2.appendParam("homepage_entrance_status", strLJJIIJZLJL);
                    InterfaceC21628319du mainPageAbility = ezHomePage.getMainPageAbility();
                    if (mainPageAbility == null || (selectedAwemeInCurTab = mainPageAbility.getSelectedAwemeInCurTab()) == null || (aid = selectedAwemeInCurTab.getAid()) == null) {
                        aid = "";
                    }
                    eventMapBuilderNewBuilder2.appendParam("homepage_group_id", aid);
                    if (homeSideBarAbility == null || (strLJI = homeSideBarAbility.LJI()) == null) {
                        strLJI = "";
                    }
                    eventMapBuilderNewBuilder2.appendParam("homepage_biz_id", strLJI);
                    if (homeSideBarAbility == null || (strLJIIL = homeSideBarAbility.LJIIL()) == null) {
                        strLJIIL = "";
                    }
                    eventMapBuilderNewBuilder2.appendParam("homepage_component_id", strLJIIL);
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    eventMapBuilderNewBuilder2.appendParam("top_right_hint", strLIZJ);
                    if (strOptString == null) {
                        str2 = "";
                    } else {
                        str2 = strOptString;
                    }
                    eventMapBuilderNewBuilder2.appendParam("top_right_hint_type", str2);
                    eventMapBuilderNewBuilder2.appendParam("sidebar_card_recommend", strLIZIZ);
                    if (strLJ == null) {
                        strLJ = "";
                    }
                    eventMapBuilderNewBuilder2.appendParam("siderbar_card_type", strLJ);
                    eventMapBuilderNewBuilder2.appendParam("siderbar_card_position", i);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.SideBarEventReport", "com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.SideBarEventReport", "mpClick", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
                }
                C0XGQ c0xgq = recentlyUseAppsComponent.f11260O;
                c0xgq.getClass();
                String strLIZ6 = c0xgs.LIZ();
                if (strLIZ6 != null) {
                    c0xgq.LIZJ.add(strLIZ6);
                }
                if (c0xgs.LJIIIZ() != 1 && c0xgs.LJIIIZ() != 2) {
                    SmartRouter.buildRoute(recentlyUseAppsComponent.a.LIZ.requireContext(), c0xgs.LJIIIIZZ()).open();
                    return;
                }
                SchemaInfo.Builder builderLJJLI = RecentlyUseAppsComponent.LJJLI(c0xgs);
                String strLJII2 = c0xgs.LJII();
                if (strLJII2 == null) {
                    strLJII2 = "";
                }
                builderLJJLI.bdpLogField("mp_recommend", strLJII2);
                InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = recentlyUseAppsComponent.LJJIII();
                if (interfaceC829820Wa9LJJIII == null || (enterFrom2 = interfaceC829820Wa9LJJIII.getEnterFrom()) == null) {
                    enterFrom2 = "";
                }
                builderLJJLI.bdpLogField("homepage_enter_from", enterFrom2);
                InterfaceC829820Wa9 interfaceC829820Wa9LJJIII2 = recentlyUseAppsComponent.LJJIII();
                if (interfaceC829820Wa9LJJIII2 == null || (enterMethod2 = interfaceC829820Wa9LJJIII2.getEnterMethod()) == null) {
                    enterMethod2 = "";
                }
                builderLJJLI.bdpLogField("homepage_enter_method", enterMethod2);
                InterfaceC829820Wa9 interfaceC829820Wa9LJJIII3 = recentlyUseAppsComponent.LJJIII();
                if (interfaceC829820Wa9LJJIII3 == null || (strLJJIIJZLJL2 = interfaceC829820Wa9LJJIII3.LJJIIJZLJL()) == null) {
                    strLJJIIJZLJL2 = "";
                }
                builderLJJLI.bdpLogField("homepage_entrance_status", strLJJIIJZLJL2);
                InterfaceC21628319du mainPageAbility2 = EzHomePage.INSTANCE.getMainPageAbility();
                if (mainPageAbility2 == null || (selectedAwemeInCurTab2 = mainPageAbility2.getSelectedAwemeInCurTab()) == null || (aid2 = selectedAwemeInCurTab2.getAid()) == null) {
                    aid2 = "";
                }
                builderLJJLI.bdpLogField("homepage_group_id", aid2);
                InterfaceC829820Wa9 interfaceC829820Wa9LJJIII4 = recentlyUseAppsComponent.LJJIII();
                if (interfaceC829820Wa9LJJIII4 == null || (strLJI2 = interfaceC829820Wa9LJJIII4.LJI()) == null) {
                    strLJI2 = "";
                }
                builderLJJLI.bdpLogField("homepage_biz_id", strLJI2);
                InterfaceC829820Wa9 interfaceC829820Wa9LJJIII5 = recentlyUseAppsComponent.LJJIII();
                if (interfaceC829820Wa9LJJIII5 == null || (strLJIIL2 = interfaceC829820Wa9LJJIII5.LJIIL()) == null) {
                    strLJIIL2 = "";
                }
                builderLJJLI.bdpLogField("homepage_component_id", strLJIIL2);
                String strLIZJ2 = c0xgs.LIZJ();
                if (strLIZJ2 == null) {
                    strLIZJ2 = "";
                }
                builderLJJLI.bdpLogField("top_right_hint", strLIZJ2);
                if (strOptString == null) {
                    strOptString = "";
                }
                builderLJJLI.bdpLogField("top_right_hint_type", strOptString);
                C0XGV c0xgv2 = recentlyUseAppsComponent.P;
                if (c0xgv2 == null || (strLIZIZ2 = c0xgv2.LIZIZ()) == null) {
                    strLIZIZ2 = "";
                }
                builderLJJLI.bdpLogField("sidebar_card_recommend", strLIZIZ2);
                builderLJJLI.bdpLogField("uniq_id", String.valueOf(recentlyUseAppsComponent.R));
                String strLJ2 = c0xgs.LJ();
                if (strLJ2 != null) {
                    str3 = strLJ2;
                }
                builderLJJLI.bdpLogField("siderbar_card_type", str3);
                builderLJJLI.bdpLogField("siderbar_card_position", String.valueOf(i));
                SchemaInfo schemaInfoBuild = builderLJJLI.build();
                if (schemaInfoBuild != null) {
                    schema = schemaInfoBuild.toSchema();
                } else {
                    schema = null;
                }
                if (!StringUtilsKt.isNonNullOrEmpty(schema)) {
                    return;
                }
                IMiniAppDistributeService iMiniAppDistributeServiceLJ = MiniAppDistributeService.LJ();
                String HOMEPAGE = MicroConstants.Scene.HOMEPAGE;
                Intrinsics.checkNotNullExpressionValue(HOMEPAGE, "HOMEPAGE");
                com.ss.android.ugc.aweme.miniapp_distribute.a aVarLIZIZ = iMiniAppDistributeServiceLJ.LIZIZ(new C19868312hi(HOMEPAGE, "sidebar_card", com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.q.LIZ(), "solid_entrance", com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.q.LIZ(), "sidebar_card", DistributeType.NATIVE));
                aVarLIZIZ.LIZ = schema;
                aVarLIZIZ.LIZ(recentlyUseAppsComponent.a.LIZ.requireContext(), null);
            }
        }

        public l(C849740XEz c849740XEz, RecentlyUseAppsComponent recentlyUseAppsComponent) {
            this.LIZ = c849740XEz;
            this.LIZIZ = recentlyUseAppsComponent;
        }
    }

    public static final class d implements Runnable {
        public CallbackRunnable _d_p;

        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecentlyUseAppsComponent.this.LJJLIIIJLJLI();
        }
    }

    public static final class n implements IHomePageBubbleListener {
        public final /* synthetic */ IHomePageBubbleListener LIZ;
        public final /* synthetic */ RecentlyUseAppsComponent LIZIZ;
        public final /* synthetic */ String LIZJ;

        @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
        public final void onClick() {
            IHomePageBubbleListener iHomePageBubbleListener = this.LIZ;
            if (iHomePageBubbleListener != null) {
                iHomePageBubbleListener.onClick();
            }
        }

        @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
        public final void onDismiss() {
            IHomePageBubbleListener iHomePageBubbleListener = this.LIZ;
            if (iHomePageBubbleListener != null) {
                iHomePageBubbleListener.onDismiss();
            }
        }

        @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
        public final void onResult(int i) {
            IHomePageBubbleListener iHomePageBubbleListener = this.LIZ;
            if (iHomePageBubbleListener != null) {
                iHomePageBubbleListener.onResult(i);
            }
            RecentlyUseAppsComponent recentlyUseAppsComponent = this.LIZIZ;
            String str = this.LIZJ;
            recentlyUseAppsComponent.getClass();
            if (str != null && i == 0) {
                List<?> list = recentlyUseAppsComponent.r.a;
                Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
                for (Object obj : list) {
                    if (obj instanceof C0XGS) {
                        C0XGS c0xgs = (C0XGS) obj;
                        if (c0xgs.LJIIIZ() == 2 && Intrinsics.areEqual(c0xgs.LIZ(), str)) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_game");
                            eventMapBuilderNewBuilder.appendParam("mp_id", c0xgs.LIZ());
                            eventMapBuilderNewBuilder.appendParam("mp_name", c0xgs.LIZIZ());
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_homepage_lottie_bubble_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyUseAppsComponent", "com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyUseAppsComponent", "reportShowBubbleEvent", "(Ljava/lang/String;I)V", "0");
                        }
                    }
                }
            }
        }

        public n(C0XOV c0xov, RecentlyUseAppsComponent recentlyUseAppsComponent, String str) {
            this.LIZ = c0xov;
            this.LIZIZ = recentlyUseAppsComponent;
            this.LIZJ = str;
        }
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        return AccountProxyService.userService().isLogin();
    }

    public static final class b implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ C0XGO a;

        public b(C0XGO c0xgo) {
            this.a = c0xgo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MiniAppServiceProxy.inst().getService().preloadMiniApp(this.a.LIZLLL());
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIJZLJL() {
        TransmitHandler transmitHandler = this.N;
        if (transmitHandler != null) {
            QmiHandler.removeMessages2(transmitHandler, 1);
        }
        C849800XFf c849800XFf = this.f;
        if (c849800XFf != null) {
            c849800XFf.LIZ(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        this.x = null;
        this.R = System.currentTimeMillis();
        this.W++;
        this.f11261X = true;
        this.f11262Y = true;
        this.U = 0;
        this.V = 0;
    }

    public static final class f implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ String b;

        public f(String str) {
            this.b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (RecentlyUseAppsComponent.this.f11261X) {
                RecentlyUseAppsComponent.this.f11261X = false;
                String str = "2";
                if (RecentlyUseAppsComponent.this.W <= 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    RecentlyUseAppsComponent recentlyUseAppsComponent = RecentlyUseAppsComponent.this;
                    long j = jCurrentTimeMillis - recentlyUseAppsComponent.S;
                    if (recentlyUseAppsComponent.U != 2) {
                        str = ProfileManager.VERSION;
                    }
                    com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.q.LIZIZ(j, str, this.b);
                    return;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                RecentlyUseAppsComponent recentlyUseAppsComponent2 = RecentlyUseAppsComponent.this;
                long j2 = jCurrentTimeMillis2 - recentlyUseAppsComponent2.R;
                if (recentlyUseAppsComponent2.U != 2) {
                    str = ProfileManager.VERSION;
                }
                com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.q.LIZJ(j2, str, this.b);
            }
        }
    }

    public static final class g implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ String b;

        public g(String str) {
            this.b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (RecentlyUseAppsComponent.this.f11262Y) {
                RecentlyUseAppsComponent.this.f11262Y = false;
                String str = "2";
                if (RecentlyUseAppsComponent.this.W <= 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    RecentlyUseAppsComponent recentlyUseAppsComponent = RecentlyUseAppsComponent.this;
                    long j = jCurrentTimeMillis - recentlyUseAppsComponent.S;
                    if (recentlyUseAppsComponent.U != 2) {
                        str = ProfileManager.VERSION;
                    }
                    com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.q.LIZIZ(j, str, this.b);
                    return;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                RecentlyUseAppsComponent recentlyUseAppsComponent2 = RecentlyUseAppsComponent.this;
                long j2 = jCurrentTimeMillis2 - recentlyUseAppsComponent2.R;
                if (recentlyUseAppsComponent2.U != 2) {
                    str = ProfileManager.VERSION;
                }
                com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.q.LIZJ(j2, str, this.b);
            }
        }
    }

    public static final class o implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ Triple<String, IHomePageBubbleListener, String> b;

        /* JADX WARN: Multi-variable type inference failed */
        public o(Triple<String, ? extends IHomePageBubbleListener, String> triple) {
            this.b = triple;
        }

        @Override // java.lang.Runnable
        public final void run() {
            InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = RecentlyUseAppsComponent.this.LJJIII();
            if (interfaceC829820Wa9LJJIII != null) {
                interfaceC829820Wa9LJJIII.LJJIJLIJ(RecentlyUseAppsComponent.this.a.LIZJ, this.b.getFirst(), this.b.getSecond(), this.b.getThird());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        C849800XFf c849800XFf;
        if (this.T && LJJJJLL()) {
            HomeSideBarDataViewModel homeSideBarDataViewModel = this.p;
            if (homeSideBarDataViewModel != null) {
                homeSideBarDataViewModel.Yk1(CollectionsKt__CollectionsJVMKt.listOf(this.a.LIZJ), true);
            }
            C1BQX.LIZIZ.LIZLLL("RecentlyAppsComponent", "onComponentShow update net");
        }
        this.T = true;
        if (LJJJJLL() && (c849800XFf = this.f) != null) {
            c849800XFf.LIZ(true);
        }
    }

    public final boolean LJJJZ() {
        C830220Wan c830220Wan;
        List<C830190Wak> listLJFF;
        C830220Wan c830220Wan2 = this.Q;
        if (c830220Wan2 == null || !c830220Wan2.LJI() || (c830220Wan = this.Q) == null || (listLJFF = c830220Wan.LJFF()) == null || listLJFF.size() <= 0 || this.G == null) {
            return false;
        }
        return true;
    }

    public final void LJJLIIIJILLIZJL() {
        if (LJJJZ()) {
            return;
        }
        this.D = false;
        this.r.a.clear();
        this.r.notifyDataSetChanged();
        LJJJLIIL(null, Boolean.FALSE);
        C849800XFf c849800XFf = this.f;
        if (c849800XFf != null) {
            c849800XFf.LIZ(false);
        }
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        String str;
        Double d2;
        super.LJJIIZI();
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            this.p = (HomeSideBarDataViewModel) ViewModelProviders.of(activity).get(HomeSideBarDataViewModel.class);
        }
        Object obj = this.a.LJ.get("module_appear_apps");
        if ((obj instanceof Double) && (d2 = (Double) obj) != null) {
            this.A = (int) d2.doubleValue();
        }
        Object obj2 = this.a.LJ.get("schema_url");
        if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
            str = "";
        }
        this.E = str;
        this.S = System.currentTimeMillis();
    }

    public final void LJJLJLI() {
        RecyclerView.Adapter adapter;
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII;
        TransmitHandler transmitHandler = this.N;
        if (transmitHandler != null) {
            QmiHandler.removeMessages2(transmitHandler, 1);
        }
        ViewPager2 viewPager2 = this.f11259J;
        if (viewPager2 != null && (adapter = viewPager2.getAdapter()) != null && adapter.getItemCount() >= 2 && (interfaceC829820Wa9LJJIII = LJJIII()) != null && interfaceC829820Wa9LJJIII.LJIILIIL()) {
            TransmitHandler transmitHandler2 = this.N;
            if (transmitHandler2 != null) {
                transmitHandler2.sendEmptyMessageDelayed(1, 4000L);
                return;
            }
            TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new p());
            QmiHandler.setName2(transmitHandler3, "RecentlyUseAppsComponent_startHighValueAppsAutoScroll_mHighValuePagerHandler");
            TransmitHandler transmitHandler4 = transmitHandler3;
            this.N = transmitHandler4;
            if (transmitHandler4 != null) {
                transmitHandler4.sendEmptyMessageDelayed(1, 4000L);
            }
        }
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        super.LJJIL();
        AsyncDifferConfig.Builder builder = new AsyncDifferConfig.Builder((DiffUtil.ItemCallback) this.H0.getValue());
        builder.setBackgroundThreadExecutor(ThreadPoolHelper.getIOExecutor());
        AsyncDifferConfig asyncDifferConfigBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(asyncDifferConfigBuild, "build(...)");
        AsyncListDiffer<C0XGS> asyncListDiffer = new AsyncListDiffer<>(new AdapterListUpdateCallback(this.r), (AsyncDifferConfig<C0XGS>) asyncDifferConfigBuild);
        this.r.a = asyncListDiffer.getCurrentList();
        this.Z = asyncListDiffer;
        Disposable disposableSubscribe = Observable.fromCallable(new ACallableS407S0100000_20(this, 21)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 255), 42), new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(164), 42));
        Intrinsics.checkNotNull(disposableSubscribe);
        LJJJJJ(disposableSubscribe);
        HomeSideBarDataViewModel homeSideBarDataViewModel = this.p;
        if (homeSideBarDataViewModel != null) {
            homeSideBarDataViewModel.bl1(this.a.LIZJ, this, new AObjectS158S0100000_20(this, 60));
            homeSideBarDataViewModel.b.observe(this, new AObjectS158S0100000_20(this, 61));
            homeSideBarDataViewModel.c.observe(this, new AObjectS158S0100000_20(this, 62));
        }
        if (this.p == null) {
            C1BQX.LIZIZ.LIZ("RecentlyAppsComponent", "view model null");
        }
    }

    public final String LJJL() throws JSONException {
        String enterFrom;
        String enterMethod;
        String strLJJIIJZLJL;
        String aid;
        String strLJI;
        String strLJIIL;
        String strLIZIZ;
        Aweme selectedAwemeInCurTab;
        JSONObject jSONObject = new JSONObject();
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        String str = "";
        if (interfaceC829820Wa9LJJIII == null || (enterFrom = interfaceC829820Wa9LJJIII.getEnterFrom()) == null) {
            enterFrom = "";
        }
        jSONObject.put("homepage_enter_from", enterFrom);
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII2 = LJJIII();
        if (interfaceC829820Wa9LJJIII2 == null || (enterMethod = interfaceC829820Wa9LJJIII2.getEnterMethod()) == null) {
            enterMethod = "";
        }
        jSONObject.put("homepage_enter_method", enterMethod);
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII3 = LJJIII();
        if (interfaceC829820Wa9LJJIII3 == null || (strLJJIIJZLJL = interfaceC829820Wa9LJJIII3.LJJIIJZLJL()) == null) {
            strLJJIIJZLJL = "";
        }
        jSONObject.put("homepage_entrance_status", strLJJIIJZLJL);
        InterfaceC21628319du mainPageAbility = EzHomePage.INSTANCE.getMainPageAbility();
        if (mainPageAbility == null || (selectedAwemeInCurTab = mainPageAbility.getSelectedAwemeInCurTab()) == null || (aid = selectedAwemeInCurTab.getAid()) == null) {
            aid = "";
        }
        jSONObject.put("homepage_group_id", aid);
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII4 = LJJIII();
        if (interfaceC829820Wa9LJJIII4 == null || (strLJI = interfaceC829820Wa9LJJIII4.LJI()) == null) {
            strLJI = "";
        }
        jSONObject.put("homepage_biz_id", strLJI);
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII5 = LJJIII();
        if (interfaceC829820Wa9LJJIII5 == null || (strLJIIL = interfaceC829820Wa9LJJIII5.LJIIL()) == null) {
            strLJIIL = "";
        }
        jSONObject.put("homepage_component_id", strLJIIL);
        C0XGV c0xgv = this.P;
        if (c0xgv != null && (strLIZIZ = c0xgv.LIZIZ()) != null) {
            str = strLIZIZ;
        }
        jSONObject.put("sidebar_card_recommend", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJL() {
        Object objCreateFailure;
        Bundle routeParams;
        if (this.D) {
            LJJLIIIJILLIZJL();
        }
        TransmitHandler transmitHandler = this.N;
        if (transmitHandler != null) {
            QmiHandler.removeMessages2(transmitHandler, 1);
        }
        C0XGQ c0xgq = this.f11260O;
        List<C0XGT> listLIZJ = c0xgq.LIZ.LIZJ();
        if (listLIZJ != null) {
            for (C0XGT c0xgt : listLIZJ) {
                c0xgt.LIZLLL(CollectionsKt___CollectionsKt.contains(c0xgq.LIZJ, c0xgt.LIZ()));
            }
        }
        List<C0XGR> listLIZ = c0xgq.LIZ.LIZ();
        if (listLIZ != null) {
            for (C0XGR c0xgr : listLIZ) {
                Set<String> set = c0xgq.LIZLLL;
                new StringBuilder();
                c0xgr.LIZLLL(set.contains(O.C(c0xgr.LIZ(), c0xgr.LIZIZ())));
                Set<String> set2 = c0xgq.LJ;
                new StringBuilder();
                c0xgr.LJI(set2.contains(O.C(c0xgr.LIZ(), c0xgr.LIZIZ())));
            }
        }
        C0XGU c0xguLIZIZ = c0xgq.LIZ.LIZIZ();
        if (c0xguLIZIZ != null) {
            c0xguLIZIZ.LIZ(c0xgq.LIZIZ);
        }
        IMiniAppPlatformService iMiniAppPlatformServiceLIZ = MiniAppPlatformServiceImpl.LIZ();
        try {
            objCreateFailure = GsonProvider.CC.get().getGson().toJsonTree(c0xgq.LIZ).getAsJsonObject();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.si.com3.rec10.be.RecentlyAppReporter", "reportBdpExtra", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        JsonObject jsonObject = new JsonObject();
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = jsonObject;
        }
        JsonObject jsonObject2 = (JsonObject) objCreateFailure;
        Intrinsics.checkNotNull(jsonObject2);
        iMiniAppPlatformServiceLIZ.reportMiniAppHomepageSideBar(jsonObject2);
        c0xgq.LIZ.LIZLLL();
        c0xgq.LIZJ.clear();
        c0xgq.LIZLLL.clear();
        c0xgq.LJ.clear();
        c0xgq.LIZIZ = false;
        InterfaceC1146810fq8 homeRouteAbility = EzHomePage.INSTANCE.getHomeRouteAbility();
        if (homeRouteAbility != null && (routeParams = homeRouteAbility.getRouteParams()) != null) {
            routeParams.putString("distribute_extra", null);
        }
        ((ArrayList) com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.b.LIZ).clear();
        this.T = false;
        this.x = null;
        this.y = false;
    }

    public final void LJJLIIIJL() {
        String string;
        CharSequence text;
        JSONObject jSONObject;
        this.f11260O.LIZIZ = true;
        Uri.Builder builderAppendQueryParameter = Uri.parse(this.E).buildUpon().appendQueryParameter("homepage_param_dict", LJJL());
        if (StringsKt__StringsKt.contains$default((CharSequence) this.E, (CharSequence) "lynx_mp_landing_page_douyin", false, 2, (Object) null)) {
            Object objLIZ = NativeProviderFactory.LIZ(AppContextManager.INSTANCE.getApplicationContext()).LIZ("lynx_mp_landing_page", "landing_page_cache_data", "native", null);
            if (objLIZ == null || (jSONObject = FormatExtensionKtKt.toJSONObject(objLIZ)) == null) {
                jSONObject = new JSONObject();
            }
            if (jSONObject.length() > 0) {
                builderAppendQueryParameter.appendQueryParameter("initial_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).appendQueryParameter("miniapp_user_cache_id", AccountProxyService.get().userService().getCurUserId());
            }
        }
        Uri uriBuild = builderAppendQueryParameter.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        String miniAppEnterFrom = HomeSideBarServiceProxy.INSTANCE.getMiniAppEnterFrom();
        Uri.Builder builderClearQuery = uriBuild.buildUpon().clearQuery();
        Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            if (!Intrinsics.areEqual(str, "enter_from")) {
                builderClearQuery.appendQueryParameter(str, uriBuild.getQueryParameter(str));
            }
        }
        builderClearQuery.appendQueryParameter("enter_from", miniAppEnterFrom);
        Uri uriBuild2 = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild2, "build(...)");
        SmartRouter.buildRoute(this.a.LIZ.requireContext(), uriBuild2.toString()).open();
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        C0XD3 c0xd3 = new C0XD3();
        c0xd3.LIZLLL(this.a.LIZJ);
        c0xd3.LIZJ = "recent_used_all";
        c0xd3.LJ(this.E);
        DuxTextView duxTextView = this.F;
        if (duxTextView == null || (text = duxTextView.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        c0xd3.LIZIZ = string;
        C0XD4 c0xd4LIZ = c0xd3.LIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("click_index", String.valueOf(0));
        linkedHashMap.put("click_type", String.valueOf(-100));
        homeSideBarServiceProxy.mobSideBarCellClick(c0xd4LIZ, false, null, linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0376  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJLJLI() {
        /*
            Method dump skipped, instructions count: 939
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyUseAppsComponent.LJJLIIIJLJLI():void");
    }

    @Override // X.AbstractC849680XEt
    public final void LJJJJZ(C849740XEz adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        adapter.LLLLJI(C0XGS.class, new RecentlyAppViewBinder(LJJIII(), this.a.LIZIZ, new l(adapter, this)));
    }

    public final void LJJLJ(long j) {
        Triple<String, ? extends IHomePageBubbleListener, String> triple = this.x;
        if (triple != null) {
            ThreadUtils.LIZJ(j, new o(triple));
        }
        this.x = null;
        this.y = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentlyUseAppsComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.A = 1;
        this.B = 3;
        this.C = 6;
        this.E = "";
        this.f11260O = new C0XGQ();
        this.f11261X = true;
        this.f11262Y = true;
        this.H0 = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(489));
        this.P0 = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(490));
        this.V0 = true;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0WYv, android.view.View] */
    public final C829420WYv LJJJLZIJ(C830190Wak c830190Wak) {
        final Context contextRequireContext = this.a.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final boolean z = this.a.LIZIZ;
        final InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        ?? r3 = new LinearLayout(contextRequireContext, z, interfaceC829820Wa9LJJIII, this) { // from class: X.0WYv
            public final boolean a;
            public final InterfaceC829820Wa9 b;
            public final LifecycleOwner c;
            public final SmartImageView d;
            public final TextView e;
            public final HomeSideBarImgHelper f;

            @Override // android.view.ViewGroup, android.view.View
            public final void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                this.f.LIZIZ();
            }

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.rec10.RecentAppBottomEntryView", "com_ss_android_ugc_aweme_sidebar_component_recentlyapp_RecentAppBottomEntryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void setIcon(X.C829430WYw r5) {
                /*
                    r4 = this;
                    com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy r1 = com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy.INSTANCE
                    boolean r0 = r4.a
                    int r3 = r1.getSideBarCellPlaceHolderRes(r0)
                    boolean r0 = r4.a
                    r2 = 0
                    if (r0 == 0) goto L35
                    if (r5 == 0) goto L3c
                    java.lang.String r0 = r5.LIZ()
                L13:
                    com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
                    com.bytedance.lighten.core.ScaleType r0 = com.bytedance.lighten.core.ScaleType.CENTER_CROP
                    r1.actualImageScaleType(r0)
                    java.lang.String r0 = "HomeSideBar_RecentAppBottomEntryView"
                    r1.callerId(r0)
                    com.bytedance.lighten.loader.SmartImageView r0 = r4.d
                    r1.into(r0)
                    r1.placeholder(r3)
                    com.ss.android.ugc.aweme.sidebar.utils.HomeSideBarImgHelper r0 = r4.f
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                    r0.getClass()
                    r0.LIZ(r1, r2)
                    return
                L35:
                    if (r5 == 0) goto L3c
                    java.lang.String r0 = r5.LIZIZ()
                    goto L13
                L3c:
                    r0 = r2
                    goto L13
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C829420WYv.setIcon(X.0WYw):void");
            }

            public final void setTitle(String str) {
                int i;
                if (str == null) {
                    return;
                }
                if (str.length() > 5) {
                    StringBuilder sb = StringBuilderCache.get();
                    String strSubstring = str.substring(0, 4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    sb.append("...");
                    str = StringBuilderCache.release(sb);
                }
                TextView textView = this.e;
                if (textView != null) {
                    Context context = getContext();
                    if (this.a) {
                        i = R.color.__res_0x7f0613ba;
                    } else {
                        i = R.color.__res_0x7f0613bb;
                    }
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
                }
                TextView textView2 = this.e;
                if (textView2 != null) {
                    textView2.setText(str);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                int i;
                super(contextRequireContext, null, 0);
                Intrinsics.checkNotNullParameter(contextRequireContext, "context");
                this.a = z;
                this.b = interfaceC829820Wa9LJJIII;
                this.c = this;
                LayoutInflater.from(contextRequireContext).inflate(R.layout.__res_0x7f0d15b8, this);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -2));
                setPadding(DuxUnitExtensionKt.dp2px(3), DuxUnitExtensionKt.dp2px(9), DuxUnitExtensionKt.dp2px(3), DuxUnitExtensionKt.dp2px(9));
                setGravity(17);
                if (z) {
                    i = R.drawable.__res_0x7f0824c2;
                } else {
                    i = R.drawable.__res_0x7f0824c3;
                }
                setBackground(ContextCompat.getDrawable(contextRequireContext, i));
                this.d = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kzk);
                this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0nu_res_0x7f0aad92);
                this.f = new HomeSideBarImgHelper(interfaceC829820Wa9LJJIII, this);
            }
        };
        r3.setTitle(c830190Wak.LJ());
        r3.setIcon(c830190Wak.LIZJ());
        C1258404pP.LIZJ(r3, new ALambdaS493S0200000_20(this, c830190Wak, 65));
        return r3;
    }

    public final boolean LJJLIIIIJ(int i) {
        if (i > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Context contextRequireContext = this.a.LIZ.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (jCurrentTimeMillis - MiniAppLaunchSpUtil.getLastLaunchTime(contextRequireContext) >= TimeUnit.DAYS.toMillis(i)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final class p implements Handler.Callback {
        public p() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                LIZ(message);
                StackCarrier.restore();
                return true;
            } catch (Throwable th) {
                StackCarrier.restore();
                throw th;
            }
        }

        public final void LIZ(Message it) {
            int currentItem;
            Intrinsics.checkNotNullParameter(it, "it");
            ViewPager2 viewPager2 = RecentlyUseAppsComponent.this.f11259J;
            if (viewPager2 != null) {
                currentItem = viewPager2.getCurrentItem();
            } else {
                currentItem = 0;
            }
            ViewPager2 viewPager22 = RecentlyUseAppsComponent.this.f11259J;
            if (viewPager22 != null) {
                InterpolatorC849690XEu interpolatorC849690XEu = new InterpolatorC849690XEu(0.65f, 0.0f, 0.35f, 1.0f);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, viewPager22.getHeight() * ((currentItem + 1) - viewPager22.getCurrentItem()));
                valueAnimatorOfInt.addUpdateListener(new AUListenerS218S0200000_20(viewPager22, new Ref.IntRef(), 11));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new j(viewPager22));
                valueAnimatorOfInt.setInterpolator(interpolatorC849690XEu);
                valueAnimatorOfInt.setDuration(640L);
                valueAnimatorOfInt.start();
            }
            TransmitHandler transmitHandler = RecentlyUseAppsComponent.this.N;
            if (transmitHandler != null) {
                transmitHandler.sendEmptyMessageDelayed(1, 4000L);
            }
        }
    }

    public static SchemaInfo.Builder LJJLI(C0XGS bean) {
        SchemaInfo.Builder builder;
        SchemaInfo.Host host;
        Intrinsics.checkNotNullParameter(bean, "bean");
        String strLJIIIIZZ = bean.LJIIIIZZ();
        if (strLJIIIIZZ != null && strLJIIIIZZ.length() != 0) {
            builder = new SchemaInfo.Builder(bean.LJIIIIZZ());
        } else {
            builder = new SchemaInfo.Builder();
            builder.protocol("sslocal");
            if (bean.LJIIIZ() == 1) {
                host = SchemaInfo.Host.MICROAPP;
            } else {
                host = SchemaInfo.Host.MICROGAME;
            }
            builder.host(host);
            String strLIZ = bean.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            builder.appId(strLIZ);
            builder.versionType(SchemaInfo.VersionType.current);
        }
        String strLIZ2 = com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.q.LIZ();
        String HOMEPAGE = MicroConstants.Scene.HOMEPAGE;
        Intrinsics.checkNotNullExpressionValue(HOMEPAGE, "HOMEPAGE");
        builder.scene(HOMEPAGE);
        builder.bdpLogLaunchFrom(strLIZ2);
        builder.bdpLogLocation("sidebar_card");
        builder.bdpLogField("entrance_form", "solid_entrance");
        builder.bdpLogField("enter_from_merge", strLIZ2);
        builder.bdpLogField("enter_position", "sidebar_card");
        return builder;
    }

    public static void LJJLIIIJLLLLLLLZ(C0XGS c0xgs) {
        String schema;
        String strLIZ = c0xgs.LIZ();
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#preloadMiniAppPkg ");
        sb.append(strLIZ);
        sb.append(' ');
        sb.append(c0xgs.LIZIZ());
        c1bqx.LIZLLL("RecentlyAppsComponent", StringBuilderCache.release(sb));
        SchemaInfo schemaInfoBuild = LJJLI(c0xgs).build();
        if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null && schema.length() != 0) {
            MiniAppServiceProxy.inst().getService().preloadMiniApp(schema);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJI(String itemId) {
        C0XGS c0xgs;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        List<?> list = this.r.a;
        Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if ((obj instanceof C0XGS) && (c0xgs = (C0XGS) obj) != null && Intrinsics.areEqual(c0xgs.LIZ(), itemId)) {
                RecyclerView recyclerView = this.q;
                if (recyclerView == null || (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i)) == null) {
                    return null;
                }
                return viewHolderFindViewHolderForAdapterPosition.itemView;
            }
            i = i2;
        }
        return null;
    }

    public static final class q<T> implements ObservableOnSubscribe {
        public final /* synthetic */ String LIZ;
        public final /* synthetic */ RecentlyUseAppsComponent LIZIZ;
        public final /* synthetic */ boolean LIZJ;

        public static final class a extends TypeToken<C0XG0> {
        }

        public q(String str, RecentlyUseAppsComponent recentlyUseAppsComponent, boolean z) {
            this.LIZ = str;
            this.LIZIZ = recentlyUseAppsComponent;
            this.LIZJ = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00b5  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00c8  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00db  */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
        @Override // io.reactivex.ObservableOnSubscribe
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void subscribe(io.reactivex.ObservableEmitter<X.C0IQ9<X.C0XG0>> r10) {
            /*
                r9 = this;
                java.lang.String r2 = "RecentlyAppsComponent"
                java.lang.String r0 = "it"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                r4 = 0
                com.ss.android.ugc.aweme.utils.GsonProvider r0 = com.ss.android.ugc.aweme.utils.GsonProvider.CC.get()     // Catch: java.lang.Exception -> L42
                com.google.gson.Gson r3 = r0.getGson()     // Catch: java.lang.Exception -> L42
                java.lang.String r1 = r9.LIZ     // Catch: java.lang.Exception -> L42
                com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyUseAppsComponent$q$a r0 = new com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyUseAppsComponent$q$a     // Catch: java.lang.Exception -> L42
                r0.<init>()     // Catch: java.lang.Exception -> L42
                java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L42
                java.lang.Object r3 = r3.fromJson(r1, r0)     // Catch: java.lang.Exception -> L42
                X.0XG0 r3 = (X.C0XG0) r3     // Catch: java.lang.Exception -> L42
                if (r3 == 0) goto L66
                java.util.List r0 = r3.LIZ()     // Catch: java.lang.Exception -> L45
                if (r0 == 0) goto L66
                java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Exception -> L45
            L32:
                boolean r0 = r1.hasNext()     // Catch: java.lang.Exception -> L45
                if (r0 == 0) goto L66
                java.lang.Object r0 = r1.next()     // Catch: java.lang.Exception -> L45
                X.0XGS r0 = (X.C0XGS) r0     // Catch: java.lang.Exception -> L45
                r5.add(r0)     // Catch: java.lang.Exception -> L45
                goto L32
            L42:
                r8 = move-exception
                r3 = r4
                goto L46
            L45:
                r8 = move-exception
            L46:
                java.lang.String r7 = "java/lang/Exception"
                java.lang.String r6 = "1"
                java.lang.String r1 = "c.s.a.u.aw.min.si.rec10.RecentlyUseAppsComponent$updateData$disposable$1"
                java.lang.String r0 = "sub1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r1, r0, r7, r6)
                X.1BQX r6 = X.C1BQX.LIZIZ
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "updateData e:"
                r1.append(r0)
                r1.append(r8)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                r6.LIZ(r2, r0)
            L66:
                X.1BQX r1 = X.C1BQX.LIZIZ
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                java.lang.String r0 = "updateData newData size:"
                r6.<init>(r0)
                int r0 = r5.size()
                r6.append(r0)
                java.lang.String r0 = " appearLimit:"
                r6.append(r0)
                com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyUseAppsComponent r0 = r9.LIZIZ
                int r0 = r0.A
                r6.append(r0)
                java.lang.String r0 = " highValueList size:"
                r6.append(r0)
                if (r3 == 0) goto Ldb
                java.util.List r0 = r3.LIZJ()
                if (r0 == 0) goto Ldb
                int r0 = r0.size()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            L97:
                r6.append(r0)
                java.lang.String r0 = " fromCache:"
                r6.append(r0)
                boolean r0 = r9.LIZJ
                r6.append(r0)
                java.lang.String r0 = r6.toString()
                r1.LIZLLL(r2, r0)
                int r2 = r5.size()
                com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyUseAppsComponent r0 = r9.LIZIZ
                int r1 = r0.C
                if (r2 <= r1) goto Lc8
                r0 = 0
                java.util.List r5 = r5.subList(r0, r1)
            Lba:
                if (r3 == 0) goto Lbf
                r3.LIZIZ(r5)
            Lbf:
                X.0IQ9 r0 = new X.0IQ9
                r0.<init>(r3)
                r10.onNext(r0)
                return
            Lc8:
                int r1 = r5.size()
                com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyUseAppsComponent r0 = r9.LIZIZ
                int r0 = r0.A
                if (r1 >= r0) goto Lba
                X.0IQ9 r0 = new X.0IQ9
                r0.<init>(r4)
                r10.onNext(r0)
                return
            Ldb:
                r0 = r4
                goto L97
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyUseAppsComponent.q.subscribe(io.reactivex.ObservableEmitter):void");
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIJ(String businessId) {
        RecyclerView.Adapter adapter;
        int currentItem;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (Intrinsics.areEqual(businessId, "recently_apps") && LJJJJLL()) {
            if (((SidebarMiniAppPreloadAB.a) SidebarMiniAppPreloadAB.LIZIZ.getValue()).LIZJ()) {
                Task.callInBackground(new ACallableS407S0100000_20(this, 19));
            } else {
                Lazy lazy = SideBarMiniAppOrGameOptAB.LIZLLL;
                if (!((Boolean) lazy.getValue()).booleanValue() && !((Boolean) SideBarMiniAppOrGameOptAB.LIZIZ.getValue()).booleanValue()) {
                    LJJLIIIJLJLI();
                } else if (((Boolean) SideBarMiniAppOrGameOptAB.LIZIZ.getValue()).booleanValue()) {
                    if (((Boolean) lazy.getValue()).booleanValue()) {
                        ThreadPoolHelper.getScheduledExecutor().schedule(new d(), ((Number) SideBarMiniAppOrGameOptAB.LIZJ.getValue()).longValue(), TimeUnit.MILLISECONDS);
                    } else {
                        MapModeKtxKt.runOnUiThread(this, ((Number) SideBarMiniAppOrGameOptAB.LIZJ.getValue()).longValue(), new ALambdaS851S0100000_20(this, 509));
                    }
                } else if (((Boolean) lazy.getValue()).booleanValue()) {
                    Task.callInBackground(new ACallableS407S0100000_20(this, 20));
                }
            }
            if (!this.V0) {
                List<?> list = this.r.a;
                Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
                for (Object obj : list) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sidebar.component.recentlyapp.bean.RecentlyAppBean");
                    LJJLIIIJJIZ((C0XGS) obj);
                }
                ViewPager2 viewPager2 = this.f11259J;
                if (viewPager2 != null && (adapter = viewPager2.getAdapter()) != null && adapter.getItemCount() >= 1) {
                    ViewPager2 viewPager22 = this.f11259J;
                    if (viewPager22 != null) {
                        currentItem = viewPager22.getCurrentItem();
                    } else {
                        currentItem = 0;
                    }
                    LJJLIIIJ(currentItem);
                }
            }
            this.V0 = false;
            LJJLJLI();
        }
    }

    public final void LJJLIIIJJIZ(C0XGS c0xgs) {
        String strOptString;
        String strLIZIZ;
        String str;
        String enterFrom;
        String enterMethod;
        String strLJJIIJZLJL;
        String aid;
        String strLJI;
        String strLJIIL;
        Aweme selectedAwemeInCurTab;
        C0XGS c0xgs2;
        String str2 = "";
        try {
            String strLJFF = c0xgs.LJFF();
            if (strLJFF == null) {
                strLJFF = "";
            }
            strOptString = new JSONObject(strLJFF).optString("type", "");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.si.rec10.rec65", "orec27appcelexp6", "java/lang/Exception", ProfileManager.VERSION);
            strOptString = "";
        }
        List<?> list = this.r.a;
        Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
        Iterator<?> it = list.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                String strLIZ = null;
                if ((next instanceof C0XGS) && (c0xgs2 = (C0XGS) next) != null) {
                    strLIZ = c0xgs2.LIZ();
                }
                if (Intrinsics.areEqual(strLIZ, c0xgs.LIZ())) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        int i2 = i + 1;
        if (c0xgs.LJIIIZ() == -3) {
            String strLIZ2 = c0xgs.LIZ();
            if (strLIZ2 == null) {
                strLIZ2 = "";
            }
            String strLIZIZ2 = c0xgs.LIZIZ();
            if (strLIZIZ2 != null) {
                str2 = strLIZIZ2;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("params_for_special", "hamlet");
            eventMapBuilderNewBuilder.appendParam("world_id", strLIZ2);
            eventMapBuilderNewBuilder.appendParam("world_name", str2);
            eventMapBuilderNewBuilder.appendParam("track_from", "sidebar_entry");
            eventMapBuilderNewBuilder.appendParam("track_detail", "homepage");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("hamlet_world_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.SideBarEventReport", "com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.SideBarEventReport", "hamletShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            return;
        }
        String strLIZ3 = c0xgs.LIZ();
        if (strLIZ3 == null) {
            strLIZ3 = "";
        }
        String strLIZIZ3 = c0xgs.LIZIZ();
        if (strLIZIZ3 == null) {
            strLIZIZ3 = "";
        }
        int iLJIIIZ = c0xgs.LJIIIZ();
        String strLJII = c0xgs.LJII();
        if (strLJII == null) {
            strLJII = "";
        }
        C0XGV c0xgv = this.P;
        if (c0xgv == null || (strLIZIZ = c0xgv.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        String strLIZJ = c0xgs.LIZJ();
        String strLJ = c0xgs.LJ();
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        InterfaceC829820Wa9 homeSideBarAbility = ezHomePage.getHomeSideBarAbility();
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        if (iLJIIIZ != -2) {
            if (iLJIIIZ != 1 && iLJIIIZ == 2) {
                str = "micro_game";
            } else {
                str = "micro_app";
            }
        } else {
            str = "cloud_game";
        }
        eventMapBuilderNewBuilder2.appendParam("_param_for_special", str);
        eventMapBuilderNewBuilder2.appendParam("mp_id", strLIZ3);
        eventMapBuilderNewBuilder2.appendParam("mp_name", strLIZIZ3);
        eventMapBuilderNewBuilder2.appendParam("game_type", "micro_game");
        eventMapBuilderNewBuilder2.appendParam("entrance_form", "solid_entrance");
        eventMapBuilderNewBuilder2.appendParam("enter_from_merge", com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.q.LIZ());
        eventMapBuilderNewBuilder2.appendParam("enter_position", "sidebar_card");
        eventMapBuilderNewBuilder2.appendParam(Scene.SCENE_SERVICE, MicroConstants.Scene.HOMEPAGE);
        eventMapBuilderNewBuilder2.appendParam("launch_from", com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.q.LIZ());
        eventMapBuilderNewBuilder2.appendParam("location", "sidebar_card");
        eventMapBuilderNewBuilder2.appendParam("mp_recommend", strLJII);
        if (homeSideBarAbility == null || (enterFrom = homeSideBarAbility.getEnterFrom()) == null) {
            enterFrom = "";
        }
        eventMapBuilderNewBuilder2.appendParam("homepage_enter_from", enterFrom);
        if (homeSideBarAbility == null || (enterMethod = homeSideBarAbility.getEnterMethod()) == null) {
            enterMethod = "";
        }
        eventMapBuilderNewBuilder2.appendParam("homepage_enter_method", enterMethod);
        if (homeSideBarAbility == null || (strLJJIIJZLJL = homeSideBarAbility.LJJIIJZLJL()) == null) {
            strLJJIIJZLJL = "";
        }
        eventMapBuilderNewBuilder2.appendParam("homepage_entrance_status", strLJJIIJZLJL);
        InterfaceC21628319du mainPageAbility = ezHomePage.getMainPageAbility();
        if (mainPageAbility == null || (selectedAwemeInCurTab = mainPageAbility.getSelectedAwemeInCurTab()) == null || (aid = selectedAwemeInCurTab.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder2.appendParam("homepage_group_id", aid);
        if (homeSideBarAbility == null || (strLJI = homeSideBarAbility.LJI()) == null) {
            strLJI = "";
        }
        eventMapBuilderNewBuilder2.appendParam("homepage_biz_id", strLJI);
        if (homeSideBarAbility == null || (strLJIIL = homeSideBarAbility.LJIIL()) == null) {
            strLJIIL = "";
        }
        eventMapBuilderNewBuilder2.appendParam("homepage_component_id", strLJIIL);
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        eventMapBuilderNewBuilder2.appendParam("top_right_hint", strLIZJ);
        if (strOptString == null) {
            strOptString = "";
        }
        eventMapBuilderNewBuilder2.appendParam("top_right_hint_type", strOptString);
        eventMapBuilderNewBuilder2.appendParam("sidebar_card_recommend", strLIZIZ);
        if (strLJ != null) {
            str2 = strLJ;
        }
        eventMapBuilderNewBuilder2.appendParam("siderbar_card_type", str2);
        eventMapBuilderNewBuilder2.appendParam("siderbar_card_position", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.SideBarEventReport", "com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.SideBarEventReport", "mpShow", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJ(int r40) {
        /*
            Method dump skipped, instructions count: 985
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyUseAppsComponent.LJJLIIIJ(int):void");
    }

    public static void LJJLIL(ViewPager2 viewPager2, int i) {
        try {
            viewPager2.setCurrentItem(i, false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.si.rec10.rec65", "safsecuit", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJJLIIJ(int i, boolean z) {
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        if (interfaceC829820Wa9LJJIII != null && interfaceC829820Wa9LJJIII.LJIILIIL() && LJJJJLL()) {
            HomeSideBarServiceProxy.INSTANCE.mobRecentlyAppsShow(i, z);
        }
    }

    public final void LJJLIIIJJI(View view, String str) {
        if (Intrinsics.areEqual(str, "sidebar_card") && this.f11261X) {
            TimonTransmit.android_view_View_post(view, new f(str));
        }
        if (Intrinsics.areEqual(str, "homepage_expand") && this.f11262Y) {
            TimonTransmit.android_view_View_post(view, new g(str));
        }
    }

    public final void LJJLL(String str, boolean z) {
        Disposable disposableSubscribe = Observable.create(new q(str, this, z)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS32S0110000_20(this, z, 0), new AConsumerS107S0100000_20((Function1) new ALambdaS30S0010000_20(z, 6), 42));
        Intrinsics.checkNotNull(disposableSubscribe);
        LJJJJJ(disposableSubscribe);
    }

    @Override // X.AbstractC849680XEt, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        Double d2;
        ViewGroup viewGroup2;
        View view;
        String str;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Boolean bool;
        List list;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Object obj = this.a.LJ.get("max_show_limit");
        if (obj instanceof Double) {
            d2 = (Double) obj;
        } else {
            d2 = null;
        }
        if (d2 != null) {
            this.C = (int) d2.doubleValue();
        } else {
            this.C = 0;
        }
        this.B = 3;
        if (this.C <= 0) {
            this.C = 6;
        }
        this.z = (bundle.getInt("container_width") - 16) / this.B;
        LJJJLIIL(viewGroup, Boolean.FALSE);
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        if (homeSideBarServiceProxy.useNewStyle()) {
            this.L = homeSideBarServiceProxy.createCardModuleView(this.a);
        }
        Context contextRequireContext = this.a.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        boolean zUseNewStyle = homeSideBarServiceProxy.useNewStyle();
        Object obj2 = this.L;
        if (obj2 instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) obj2;
        } else {
            viewGroup2 = null;
        }
        View viewLJJJJL = AbstractC849680XEt.LJJJJL(contextRequireContext, viewGroup2, zUseNewStyle, this.a.LIZIZ);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.recycler_view);
        this.q = recyclerView;
        boolean z = true;
        if (recyclerView != null) {
            recyclerView.setClipChildren(false);
            recyclerView.setClipToPadding(true);
            recyclerView.setOverScrollMode(2);
            if (BdpRecentlyUseMiniAppChangeAnimation.INSTANCE.getEnable()) {
                recyclerView.setItemAnimator(null);
            }
        }
        Object obj3 = this.L;
        if (obj3 != null) {
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type android.view.View");
            view = (View) obj3;
        } else {
            view = viewLJJJJL;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.rht);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.aj3);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.a3__res_0x7f0a0b53);
        this.G = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJL, R.id.ho9);
        if (this.L != null) {
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            viewLJJJJL.setPadding(0, 0, 0, 0);
        } else {
            Object obj4 = this.a.LJ.get(MiPushMessage.KEY_TITLE);
            if (obj4 instanceof String) {
                str = (String) obj4;
            } else {
                str = null;
            }
            if (textView != null) {
                if (!StringUtilsKt.isNonNullOrEmpty(str)) {
                    str = "小程序";
                }
                textView.setText(str);
            }
        }
        this.F = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rht);
        InterfaceC849650XEq<C829490WZc> interfaceC849650XEq = this.L;
        if (interfaceC849650XEq != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = interfaceC849650XEq.getSubTitleView();
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aj3);
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a3__res_0x7f0a0b53);
        Object obj5 = this.a.LJ.get("foot_entry");
        if (!(obj5 instanceof List) || (list = (List) obj5) == null || list.size() <= 0) {
            z = false;
        }
        Object obj6 = this.a.LJ.get("unshow_more");
        if ((!(obj6 instanceof Boolean) || (bool = (Boolean) obj6) == null || !bool.booleanValue()) && !z) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                C1258404pP.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS904S0100000_20(this, 253));
            }
            if (imageView2 != null) {
                C1258404pP.LIZJ(imageView2, new ALambdaS904S0100000_20(this, 254));
            }
        } else {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        InterfaceC849650XEq<C829490WZc> interfaceC849650XEq2 = this.L;
        if (interfaceC849650XEq2 != null) {
            interfaceC849650XEq2.LLLIL(viewLJJJJL, "");
        }
        RecyclerView recyclerView2 = this.q;
        if (recyclerView2 != null) {
            if (homeSideBarServiceProxy.useNewStyle()) {
                ViewExtensionFunctionsKt.setMargin(recyclerView2, DuxUnitExtensionKt.dp2px(8), 0, DuxUnitExtensionKt.dp2px(8), 0);
            }
            recyclerView2.setLayoutManager(new SideBarGridLayoutManager(contextRequireContext, this.B));
            if (recyclerView2.getItemDecorationCount() == 0) {
                recyclerView2.addItemDecoration(new com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.f(this));
            }
        }
        return view;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJJJIZL(String text, String str, IHomePageBubbleListener iHomePageBubbleListener) {
        Intrinsics.checkNotNullParameter(text, "text");
        n nVar = new n((C0XOV) iHomePageBubbleListener, this, str);
        if (str != null && str.length() != 0 && !this.y) {
            this.x = new Triple<>(text, nVar, str);
        } else {
            super.LJJJJIZL(text, str, nVar);
        }
    }
}
