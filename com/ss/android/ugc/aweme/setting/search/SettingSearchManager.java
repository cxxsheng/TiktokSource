package com.ss.android.ugc.aweme.setting.search;

import X.C0BGZ;
import X.C0KHR;
import X.C2244351Cm6;
import X.C2244361Cm7;
import X.C2244371Cm8;
import X.C2251331CxM;
import X.C2251651Cxs;
import X.C2251661Cxt;
import X.C3130013d;
import X.C511580Jv7;
import X.C563870LxG;
import X.InterfaceC2244381Cm9;
import Y.AConsumerS107S0100000_20;
import Y.AObjectS335S0100000_48;
import Y.ATListenerS632S0100000_26;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.forms.DuxLineInputView;
import com.bytedance.dux.searchbar.DuxSearchBar;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.search.SettingSearchCancelOptUpgrade;
import com.ss.android.ugc.aweme.setting.search.SettingSearchManager;
import com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry;
import com.ss.android.ugc.aweme.setting.search.data.SettingSearchState;
import com.ss.android.ugc.aweme.setting.search.data.SettingSearchViewModel;
import com.ss.android.ugc.aweme.setting.ui.SettingNestedScrollView;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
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
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS122S0400000_48;
import kotlin.jvm.internal.ALambdaS270S0300000_48;
import kotlin.jvm.internal.ALambdaS54S0500000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes44.dex */
public final class SettingSearchManager {
    public boolean LIZIZ;
    public SettingSearchViewModel LJ;
    public Function1<? super String, Unit> LJFF;
    public List<InterfaceC2244381Cm9> LJIIJ;
    public volatile Job LJIIJJI;
    public Disposable LJIIL;
    public final Map<String, C2251651Cxs> LIZ = new LinkedHashMap();
    public String LIZJ = "";
    public final C2244351Cm6 LIZLLL = new C2244351Cm6();
    public final C2244371Cm8 LJI = new C2244371Cm8(SettingSearchRootSectionType.ACCOUNT.getValue());
    public final C2244371Cm8 LJII = new C2244371Cm8(SettingSearchRootSectionType.GENERAL.getValue());
    public final C2244371Cm8 LJIIIIZZ = new C2244371Cm8(SettingSearchRootSectionType.ABOUT.getValue());
    public final CoroutineScope LJIIIZ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(new C0KHR(CoroutineExceptionHandler.Key)));

    public static void LJFF(TextView textView) {
        CharSequence text;
        if (textView != null && (text = textView.getText()) != null && text.length() > 0) {
            textView.setText("");
        }
    }

    public final C2244361Cm7 LIZIZ(final C2251651Cxs c2251651Cxs, SettingSearchRootSectionType settingSearchRootSectionType) {
        final boolean zLIZ = C2251661Cxt.LIZ(c2251651Cxs);
        final C2244361Cm7 c2244361Cm7 = new C2244361Cm7(c2251651Cxs.LIZJ, c2251651Cxs.LJII, c2251651Cxs.LJIIIIZZ, c2251651Cxs.LJI, settingSearchRootSectionType, zLIZ);
        c2244361Cm7.LJIIIIZZ = new Function1<Context, Unit>() { // from class: com.ss.android.ugc.aweme.setting.search.SettingSearchManager$generateSearchResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                String url;
                Context it = context;
                Intrinsics.checkNotNullParameter(it, "it");
                SettingSearchManager settingSearchManager = this.this$0;
                BuildersKt__Builders_commonKt.launch$default(settingSearchManager.LJIIIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SettingSearchManager$mobClick$1(c2244361Cm7, settingSearchManager, settingSearchManager.LIZJ, null), 2, null);
                if (zLIZ) {
                    Function1<? super String, Unit> function1 = this.this$0.LJFF;
                    if (function1 != null) {
                        function1.invoke(c2251651Cxs.LIZIZ);
                    }
                } else {
                    C2251651Cxs c2251651Cxs2 = (C2251651Cxs) ((LinkedHashMap) this.this$0.LIZ).get(c2251651Cxs.LIZLLL);
                    if (c2251651Cxs2 != null && (url = c2251651Cxs2.LJ) != null && url.length() != 0) {
                        SettingSearchViewModel settingSearchViewModel = this.this$0.LJ;
                        if (settingSearchViewModel != null) {
                            settingSearchViewModel.Yk1(3);
                        }
                        C2251651Cxs c2251651Cxs3 = c2251651Cxs;
                        c2251651Cxs3.getClass();
                        Intrinsics.checkNotNullParameter(url, "url");
                        c2251651Cxs3.LIZ.LIZJ(it, url);
                    } else {
                        SettingSearchManager settingSearchManager2 = this.this$0;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c2251651Cxs.LIZIZ);
                        sb.append(" 非根&未找到父节点的 pageUrl,无法跳转");
                        String strRelease = StringBuilderCache.release(sb);
                        settingSearchManager2.getClass();
                        C2251331CxM.LIZIZ(strRelease);
                    }
                }
                return Unit.INSTANCE;
            }
        };
        return c2244361Cm7;
    }

    public static boolean LIZ(String str, String str2) {
        if (str2 != null && str2.length() != 0 && !TextUtils.isEmpty(str)) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) str2, false, 2, (Object) null)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static Pair LIZJ(List list, C2244361Cm7 c2244361Cm7) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            Iterator it = list.iterator();
            int i = 0;
            int i2 = 0;
            while (it.hasNext()) {
                InterfaceC2244381Cm9 interfaceC2244381Cm9 = (InterfaceC2244381Cm9) it.next();
                if (interfaceC2244381Cm9 instanceof C2244361Cm7) {
                    i2++;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(((C2244361Cm7) interfaceC2244381Cm9).LIZ);
                    sb2.append(',');
                    sb.append(StringBuilderCache.release(sb2));
                    if (Intrinsics.areEqual(c2244361Cm7, interfaceC2244381Cm9)) {
                        i = i2;
                    }
                } else {
                    i2 = 0;
                }
            }
            return new Pair(sb.toString(), Integer.valueOf(i));
        }
        return null;
    }

    public final void LJ(int i, DmtStatusView dmtStatusView, SettingSearchViewModel settingSearchViewModel) {
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        this.LIZJ = "";
        this.LIZLLL.setData(new ArrayList());
        C2244351Cm6 c2244351Cm6 = this.LIZLLL;
        String str = this.LIZJ;
        c2244351Cm6.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c2244351Cm6.x = str;
        C2251331CxM.LIZIZ("重置搜索词");
        if (settingSearchViewModel != null) {
            settingSearchViewModel.Yk1(i);
        }
    }

    public final void LIZLLL(final FragmentActivity fragmentActivity, DuxSearchBar duxSearchBar, DmtStatusView dmtStatusView, final TextView textView, RecyclerView recyclerView, final RelativeLayout relativeLayout, final SettingNestedScrollView settingNestedScrollView, SettingSearchViewModel settingSearchViewModel, AObjectS335S0100000_48 aObjectS335S0100000_48) {
        ImageView ivClear;
        String simpleName;
        ISettingSearchRegistry iSettingSearchRegistry;
        if (fragmentActivity == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        final SettingSearchViewModel settingSearchViewModel2 = settingSearchViewModel;
        final SettingSearchManager settingSearchManager = this;
        settingSearchManager.LJ = settingSearchViewModel2;
        settingSearchManager.LJFF = aObjectS335S0100000_48;
        ServiceManager.get();
        for (ISettingSearchRegistry registry : MonsterSingleTon.com_ss_android_ugc_aweme_setting_search_data_ISettingSearchRegistry(false)) {
            Intrinsics.checkNotNull(registry);
            Intrinsics.checkNotNullParameter(registry, "registry");
            C3130013d c3130013d = C3130013d.LIZ;
            String id = registry.getId();
            c3130013d.getClass();
            Intrinsics.checkNotNullParameter(id, "id");
            if (C3130013d.LIZJ.containsKey(id)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("命中降级逻辑,");
                sb.append(registry.getId());
                sb.append(" 注册失败");
                C2251331CxM.LIZIZ(StringBuilderCache.release(sb));
            } else {
                C2251651Cxs c2251651Cxs = new C2251651Cxs(registry);
                String str = c2251651Cxs.LIZIZ;
                if (settingSearchManager.LIZ.containsKey(str)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(c2251651Cxs.LIZIZ);
                    sb2.append(" 因 id 重复导致注册失败, 已注册类: ");
                    C2251651Cxs c2251651Cxs2 = (C2251651Cxs) ((LinkedHashMap) settingSearchManager.LIZ).get(str);
                    if (c2251651Cxs2 != null && (iSettingSearchRegistry = c2251651Cxs2.LIZ) != null) {
                        simpleName = iSettingSearchRegistry.getClass().getSimpleName();
                    } else {
                        simpleName = null;
                    }
                    sb2.append(simpleName);
                    sb2.append(", 待注册类: ");
                    sb2.append(registry.getClass().getSimpleName());
                    C2251331CxM.LIZIZ(StringBuilderCache.release(sb2));
                } else if (registry.LIZ()) {
                    settingSearchManager.LIZ.put(str, c2251651Cxs);
                }
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("注册项总数: ");
        sb3.append(settingSearchManager.LIZ.size());
        C2251331CxM.LIZIZ(StringBuilderCache.release(sb3));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("注册耗时: ");
        sb4.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        C2251331CxM.LIZIZ(StringBuilderCache.release(sb4));
        if (settingSearchViewModel2 != null) {
            settingSearchViewModel2.Yk1(0);
            NextLiveData<SettingSearchState> nextLiveData = settingSearchViewModel2.a;
            if (nextLiveData != null) {
                nextLiveData.observe(fragmentActivity, new C511580Jv7(new ALambdaS122S0400000_48(duxSearchBar, textView, settingSearchManager, fragmentActivity, 10)));
            }
        }
        final DmtStatusView dmtStatusView2 = dmtStatusView;
        if (recyclerView != null) {
            recyclerView.setAdapter(settingSearchManager.LIZLLL);
            WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(fragmentActivity);
            wrapLinearLayoutManager.setOrientation(1);
            recyclerView.setLayoutManager(wrapLinearLayoutManager);
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.1Cxv
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                    NextLiveData<SettingSearchState> nextLiveData2;
                    SettingSearchState value;
                    Integer numValueOf;
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    SettingSearchViewModel settingSearchViewModel3 = settingSearchViewModel2;
                    if (settingSearchViewModel3 != null && (nextLiveData2 = settingSearchViewModel3.a) != null && (value = nextLiveData2.getValue()) != null && (numValueOf = Integer.valueOf(value.getSearchState())) != null && numValueOf.intValue() != 1 && numValueOf.intValue() == 2) {
                        TextView textView2 = textView;
                        if (textView2 != null) {
                            textView2.setCursorVisible(false);
                        }
                        TextView textView3 = textView;
                        if (textView3 != null) {
                            textView3.clearFocus();
                        }
                        C1220130hkO.LIZJ(fragmentActivity, textView);
                    }
                }
            });
            final ALambdaS54S0500000_20 aLambdaS54S0500000_20 = new ALambdaS54S0500000_20(settingSearchManager, dmtStatusView2, relativeLayout, settingNestedScrollView, settingSearchViewModel2, 2);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView, new ATListenerS632S0100000_26(new GestureDetector(recyclerView.getContext(), new GestureDetector.OnGestureListener() { // from class: X.0BJc
                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onDown(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    return false;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                    Intrinsics.checkNotNullParameter(e2, "e2");
                    return false;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final void onLongPress(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                    Intrinsics.checkNotNullParameter(e2, "e2");
                    return false;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final void onShowPress(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onSingleTapUp(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    aLambdaS54S0500000_20.invoke();
                    return false;
                }
            }), 15));
        }
        if (duxSearchBar != null) {
            duxSearchBar.getTvSearchAction().setTextSpec(DuxTextView.TextSpec.H4S);
            DuxSearchBar.Config config = duxSearchBar.getConfig();
            settingSearchManager = settingSearchManager;
            dmtStatusView2 = dmtStatusView2;
            settingSearchViewModel2 = settingSearchViewModel2;
            config.setTextActionClickListener(new View.OnClickListener() { // from class: X.0WEr
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC824180WEr.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC824180WEr viewOnClickListenerC824180WEr, View view) {
                    String simpleName2;
                    CharSequence text;
                    TextView textView2 = textView;
                    if (textView2 != null && (text = textView2.getText()) != null && text.length() > 0) {
                        settingSearchManager.LIZIZ = true;
                        C2251331CxM.LIZIZ("取消时搜索词非空,屏蔽 onTextChange 逻辑");
                    } else if (((Boolean) SettingSearchCancelOptUpgrade.LIZ.getValue()).booleanValue()) {
                        settingSearchManager.LIZIZ = true;
                        C2251331CxM.LIZIZ("取消时搜索词为空且命中兜底实验,屏蔽 onTextChange 逻辑");
                    } else {
                        C2251331CxM.LIZIZ("取消时搜索词为空,无需屏蔽 onTextChange 逻辑");
                    }
                    SettingSearchManager settingSearchManager2 = settingSearchManager;
                    DmtStatusView dmtStatusView3 = dmtStatusView2;
                    RelativeLayout relativeLayout2 = relativeLayout;
                    NestedScrollView nestedScrollView = settingNestedScrollView;
                    settingSearchManager2.LJ(0, dmtStatusView3, settingSearchViewModel2);
                    if (nestedScrollView != null) {
                        nestedScrollView.setVisibility(0);
                    }
                    if (relativeLayout2 != null) {
                        relativeLayout2.setVisibility(8);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append(System.currentTimeMillis());
                            sb5.append(",2,");
                            sb5.append(viewOnClickListenerC824180WEr.toString());
                            sb5.append(',');
                            if (view == null) {
                                simpleName2 = null;
                            } else {
                                simpleName2 = view.getClass().getSimpleName();
                            }
                            sb5.append(simpleName2);
                            sb5.append(',');
                            sb5.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb5.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.sea.SettingSearchManager$init$4$1$1", "com_ss_android_ugc_aweme_setting_search_SettingSearchManager$init$4$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            duxSearchBar.E1(config);
            DuxLineInputView duxInputView = duxSearchBar.getDuxInputView();
            if (duxInputView != null) {
                DuxLineInputView.Config config2 = duxInputView.getConfig();
                config2.LJJIFFI = new C0BGZ() { // from class: X.1Cxx
                    @Override // X.C0BGZ
                    public final void LIZIZ() {
                    }

                    @Override // X.C0BGZ
                    public final void LIZ() {
                        C1220130hkO.LJ(2, textView);
                    }
                };
                duxInputView.P1(config2);
                Drawable drawable = ContextCompat.getDrawable(fragmentActivity, R.drawable.__res_0x7f08576c);
                if (drawable != null) {
                    duxInputView.setInputContainerBackground(drawable);
                }
            }
            DuxLineInputView duxInputView2 = duxSearchBar.getDuxInputView();
            if (duxInputView2 != null && (ivClear = duxInputView2.getIvClear()) != null) {
                ViewCompat.setAccessibilityDelegate(ivClear, new C563870LxG("清除"));
            }
        }
        if (textView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView, new View.OnTouchListener() { // from class: X.1Cxw
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    SettingSearchViewModel settingSearchViewModel3;
                    NextLiveData<SettingSearchState> nextLiveData2;
                    SettingSearchState value;
                    Integer numValueOf;
                    TextView textView2;
                    if (motionEvent.getAction() == 1 && (settingSearchViewModel3 = settingSearchViewModel2) != null && (nextLiveData2 = settingSearchViewModel3.a) != null && (value = nextLiveData2.getValue()) != null && (numValueOf = Integer.valueOf(value.getSearchState())) != null) {
                        if (numValueOf.intValue() == 0) {
                            settingSearchViewModel2.Yk1(1);
                            return false;
                        }
                        if ((numValueOf.intValue() != 2 && numValueOf.intValue() != 1 && numValueOf.intValue() != 3) || (textView2 = textView) == null) {
                            return false;
                        }
                        textView2.setCursorVisible(true);
                        return false;
                    }
                    return false;
                }
            });
            textView.addTextChangedListener(new TextWatcher() { // from class: X.0WQl
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    Disposable disposable = this.a.LJIIL;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    if (!TextUtils.isEmpty(s)) {
                        this.a.LIZJ = s.toString();
                        final SettingSearchManager settingSearchManager2 = this.a;
                        DmtStatusView dmtStatusView3 = dmtStatusView2;
                        TextView textView2 = textView;
                        settingSearchManager2.getClass();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("搜索关键词:");
                        sb5.append(settingSearchManager2.LIZJ);
                        C2251331CxM.LIZIZ(StringBuilderCache.release(sb5));
                        SettingSearchViewModel settingSearchViewModel3 = settingSearchManager2.LJ;
                        if (settingSearchViewModel3 != null) {
                            settingSearchViewModel3.Yk1(2);
                        }
                        settingSearchManager2.LJIIL = Observable.create(new ObservableOnSubscribe() { // from class: X.1Cxr
                            /* JADX WARN: Removed duplicated region for block: B:63:0x024d A[PHI: r11
                              0x024d: PHI (r11v4 com.ss.android.ugc.aweme.setting.search.SettingSearchRootSectionType) = 
                              (r11v3 com.ss.android.ugc.aweme.setting.search.SettingSearchRootSectionType)
                              (r11v5 com.ss.android.ugc.aweme.setting.search.SettingSearchRootSectionType)
                              (r11v6 com.ss.android.ugc.aweme.setting.search.SettingSearchRootSectionType)
                             binds: [B:58:0x0233, B:60:0x023f, B:62:0x024b] A[DONT_GENERATE, DONT_INLINE]] */
                            @Override // io.reactivex.ObservableOnSubscribe
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void subscribe(io.reactivex.ObservableEmitter<java.util.List<X.InterfaceC2244381Cm9>> r23) {
                                /*
                                    Method dump skipped, instructions count: 1070
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C2251641Cxr.subscribe(io.reactivex.ObservableEmitter):void");
                            }
                        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS270S0300000_48(settingSearchManager2, dmtStatusView3, textView2, 19), 51), new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(187), 51));
                        return;
                    }
                    SettingSearchManager settingSearchManager3 = this.a;
                    if (settingSearchManager3.LIZIZ) {
                        settingSearchManager3.LIZIZ = false;
                    } else {
                        settingSearchManager3.LJ(1, dmtStatusView2, settingSearchViewModel2);
                    }
                }
            });
            textView.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.1Cxu
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                    SettingSearchViewModel settingSearchViewModel3;
                    NextLiveData<SettingSearchState> nextLiveData2;
                    SettingSearchState value;
                    Integer numValueOf;
                    if (i == 3 && (settingSearchViewModel3 = this.a.LJ) != null && (nextLiveData2 = settingSearchViewModel3.a) != null && (value = nextLiveData2.getValue()) != null && (numValueOf = Integer.valueOf(value.getSearchState())) != null && (numValueOf.intValue() == 1 || numValueOf.intValue() == 2)) {
                        textView.setCursorVisible(false);
                        textView.clearFocus();
                        C1220130hkO.LIZJ(fragmentActivity, textView);
                    }
                    return false;
                }
            });
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("其他耗时: ");
        sb5.append(System.currentTimeMillis() - jCurrentTimeMillis2);
        C2251331CxM.LIZIZ(StringBuilderCache.release(sb5));
    }
}
