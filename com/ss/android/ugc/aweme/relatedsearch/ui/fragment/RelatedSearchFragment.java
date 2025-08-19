package com.ss.android.ugc.aweme.relatedsearch.ui.fragment;

import X.AbstractC1228810hyO;
import X.C04H6;
import X.C0HK7;
import X.C1334550kiw;
import X.C2269661Dlp;
import X.C2271431Dog;
import X.C2271741DpB;
import X.C2271771DpE;
import X.C2271791DpG;
import X.C2271811DpI;
import X.C2271821DpJ;
import X.C2271861DpN;
import X.C292320BRb;
import X.InterfaceC1334560kix;
import X.InterfaceC2271391Doc;
import X.InterfaceC2271931DpU;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextLoadingLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.relatedsearch.ui.fragment.RelatedSearchFragment;
import com.ss.android.ugc.aweme.visionsearch.model.data.Data;
import com.ss.android.ugc.aweme.visionsearch.model.data.PageModel;
import com.ss.android.ugc.aweme.visionsearch.model.data.Room;
import com.ss.android.ugc.aweme.visionsearch.model.data.Status;
import com.ss.android.ugc.aweme.visionsearch.model.data.VisionSearchRsp;
import com.ss.android.ugc.aweme.visionsearch.model.viewmodel.VisionSearchSharedViewModel;
import com.ss.android.ugc.aweme.visionsearch.model.viewmodel.VisionSearchViewModel;
import com.ss.android.ugc.aweme.visionsearch.ui.view.behavior.CommentBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class RelatedSearchFragment extends Fragment implements InterfaceC2271931DpU, SceneInterface {
    public static InterfaceC1334560kix o;
    public C2271741DpB j;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11959m;
    public long n;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 211));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 199));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 198));
    public final List<PageModel> g = new ArrayList();
    public String h = "";
    public boolean k = true;
    public long l = -1;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/relatedsearch/ui/fragment/RelatedSearchFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RelatedSearchFragment";
    }

    static {
        C04H6.LIZ(92.0d);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.k = true;
    }

    public final CommentBottomSheetBehavior<RelativeLayout> vV() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CommentBottomSheetBehavior) value;
    }

    public final VisionSearchSharedViewModel wV() {
        return (VisionSearchSharedViewModel) this.d.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ((LiveData) wV().b.getValue()).setValue(Boolean.FALSE);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        vV().r = null;
        ((LinkedHashMap) this.c).clear();
    }

    @Override // X.InterfaceC2271931DpU
    public final void zz() {
        if (getContext() == null) {
            return;
        }
        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.root_view), new Runnable() { // from class: X.1DpP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getView() == null) {
                    return;
                }
                this.a.vV().setState(5);
            }
        });
    }

    public final void hideFragment() {
        if (getContext() instanceof FragmentActivity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.k = false;
        if (C2271821DpJ.LJIIJJI) {
            zz();
            C2271821DpJ.LJIIJJI = false;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        VisionSearchSharedViewModel.g = context.hashCode();
        InterfaceC1334560kix interfaceC1334560kix = o;
        if (interfaceC1334560kix == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterVisionSearch");
            interfaceC1334560kix = null;
        }
        interfaceC1334560kix.LIZIZ();
    }

    public final void xV() {
        _$_findCachedViewById(R.id._4ny_res_0x7f0ac6d9).setVisibility(0);
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.lks);
        C2271821DpJ.LIZ().LIZJ();
        imageView.setImageResource(R.drawable.__res_0x7f084aaf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ptt), new ACListenerS40S0100000_2(this, 3636));
    }

    public final void initPager() {
        Integer offset;
        List<Room> searchData;
        Boolean hasMore;
        VisionSearchRsp visionSearchRsp = wV().e;
        if (visionSearchRsp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("serverRsp");
            visionSearchRsp = null;
        }
        ArrayList arrayList = new ArrayList();
        C2271791DpG c2271791DpG = wV().f;
        if (c2271791DpG == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedConfig");
            c2271791DpG = null;
        }
        PageModel pageModel = new PageModel(null, "", c2271791DpG.LJ, c2271791DpG.LIZJ, 0, c2271791DpG.LIZLLL, true, "", null);
        C2271741DpB c2271741DpBLIZ = C2271811DpI.LIZ(pageModel, this);
        boolean zBooleanValue = true;
        c2271741DpBLIZ.u = true;
        c2271741DpBLIZ.p = this;
        arrayList.add(0, c2271741DpBLIZ);
        ((ArrayList) this.g).add(pageModel);
        Data response = visionSearchRsp.getResponse();
        if (response != null && response.getSearchData() != null) {
            this.h = "";
            String str = c2271791DpG.LJ;
            double d = c2271791DpG.LIZLLL;
            String str2 = c2271791DpG.LIZJ;
            Data response2 = visionSearchRsp.getResponse();
            if (response2 != null) {
                offset = response2.getOffset();
            } else {
                offset = null;
            }
            Data response3 = visionSearchRsp.getResponse();
            if (response3 != null) {
                searchData = response3.getSearchData();
            } else {
                searchData = null;
            }
            Data response4 = visionSearchRsp.getResponse();
            if (response4 != null && (hasMore = response4.getHasMore()) != null) {
                zBooleanValue = hasMore.booleanValue();
            }
            PageModel pageModel2 = new PageModel(searchData, null, str, str2, offset, d, zBooleanValue, this.h, "from_visual_search_result");
            C2271741DpB c2271741DpBLIZ2 = C2271811DpI.LIZ(pageModel2, this);
            this.j = c2271741DpBLIZ2;
            c2271741DpBLIZ2.h = (VisionSearchViewModel) this.e.getValue();
            ((ArrayList) this.g).add(pageModel2);
            if (getContext() instanceof FragmentActivity) {
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentTransaction fragmentTransactionBeginTransaction = ((FragmentActivity) context).getSupportFragmentManager().beginTransaction();
                C2271741DpB c2271741DpB = this.j;
                Intrinsics.checkNotNull(c2271741DpB);
                fragmentTransactionBeginTransaction.replace(R.id.szp, c2271741DpB, "SearchResultPageFragment");
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
        }
    }

    public final void zV() {
        C1334550kiw startParam = wV().c;
        C2271791DpG c2271791DpG = null;
        if (startParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("visionSearchStartParam");
            startParam = null;
        }
        final String sessionId = wV().d;
        if (sessionId == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionId");
            sessionId = null;
        }
        Intrinsics.checkNotNullParameter(startParam, "startParam");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C2271771DpE.LIZIZ(startParam, sessionId);
        this.l = System.currentTimeMillis();
        InterfaceC2271391Doc interfaceC2271391DocLJ = C2271821DpJ.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to vision search：");
        sb.append(sessionId);
        interfaceC2271391DocLJ.log(4, "VisionSearchHelper", StringBuilderCache.release(sb));
        String str = startParam.LIZIZ;
        long j = startParam.LIZ;
        final String str2 = startParam.LIZLLL;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        int iLIZ = C0HK7.LIZ(activity);
        int iLIZIZ = C0HK7.LIZIZ(activity);
        VisionSearchViewModel visionSearchViewModel = (VisionSearchViewModel) this.e.getValue();
        final String strLIZ = startParam.LIZJ;
        if (strLIZ == null) {
            strLIZ = C2271821DpJ.LJFF().LIZ(str);
        }
        visionSearchViewModel.b.removeObservers(activity);
        visionSearchViewModel.b.observe(this, new Observer() { // from class: X.1Dp4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Status status;
                Integer statusCode;
                List<Room> searchData;
                C2271621Doz c2271621Doz = (C2271621Doz) obj;
                if (c2271621Doz != null && (status = c2271621Doz.LIZIZ) != null) {
                    int i = C2271601Dox.LIZ[status.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                RelatedSearchFragment relatedSearchFragment = this.a;
                                if (!relatedSearchFragment.k && relatedSearchFragment.wV().a != 5 && relatedSearchFragment.wV().a != 4) {
                                    ((DmtTextLoadingLayout) this.a._$_findCachedViewById(R.id.ga__res_0x7f0a2d33)).setVisibility(8);
                                    this.a.xV();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        this.a._$_findCachedViewById(R.id._4ny_res_0x7f0ac6d9).setVisibility(8);
                        ((DmtTextLoadingLayout) this.a._$_findCachedViewById(R.id.ga__res_0x7f0a2d33)).setVisibility(0);
                        return;
                    }
                    RelatedSearchFragment relatedSearchFragment2 = this.a;
                    if (relatedSearchFragment2.k || relatedSearchFragment2.wV().a == 5 || relatedSearchFragment2.wV().a == 4) {
                        return;
                    }
                    ((DmtTextLoadingLayout) this.a._$_findCachedViewById(R.id.ga__res_0x7f0a2d33)).setVisibility(8);
                    T t2 = c2271621Doz.LIZ;
                    if (t2 != null && (statusCode = ((VisionSearchRsp) t2).getStatusCode()) != null && statusCode.intValue() == 0) {
                        T t3 = c2271621Doz.LIZ;
                        Intrinsics.checkNotNull(t3);
                        VisionSearchRsp visionSearchRsp = (VisionSearchRsp) t3;
                        Data response = visionSearchRsp.getResponse();
                        if (response != null && (searchData = response.getSearchData()) != null && (!searchData.isEmpty())) {
                            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.a.n;
                            String groupId = strLIZ;
                            String sessionId2 = sessionId;
                            String enterFrom = str2;
                            Intrinsics.checkNotNullParameter(groupId, "groupId");
                            Intrinsics.checkNotNullParameter(sessionId2, "sessionId");
                            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                            InterfaceC2271681Dp5 interfaceC2271681Dp5LJFF = C2271821DpJ.LJFF();
                            C19904312nW c19904312nW = new C19904312nW();
                            c19904312nW.LIZIZ(jElapsedRealtime, "duration");
                            c19904312nW.LIZJ("vs_session_id", sessionId2);
                            c19904312nW.LIZJ("group_id", groupId);
                            c19904312nW.LIZJ("enterFrom", enterFrom);
                            Map<String, String> map = c19904312nW.LIZ;
                            Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
                            interfaceC2271681Dp5LJFF.onEventV3("vs_request_time", map);
                            VisionSearchSharedViewModel visionSearchSharedViewModelWV = this.a.wV();
                            visionSearchSharedViewModelWV.getClass();
                            visionSearchSharedViewModelWV.e = visionSearchRsp;
                            RelatedSearchFragment relatedSearchFragment3 = this.a;
                            relatedSearchFragment3.getClass();
                            try {
                                relatedSearchFragment3.initPager();
                                return;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rel9.ui.fra.rel15", "onRspSuccess$related_search_release", "java/lang/Throwable", ProfileManager.VERSION);
                                InterfaceC2271391Doc interfaceC2271391DocLJ2 = C2271821DpJ.LJ();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("初始化识图失败，原因:");
                                sb2.append(th);
                                interfaceC2271391DocLJ2.log(6, "VisionSearchHelper", StringBuilderCache.release(sb2));
                                relatedSearchFragment3.xV();
                                return;
                            }
                        }
                        C2271821DpJ.LJ().log(3, "VisionSearchHelper", "网络请求成功，但是无搜索结果");
                        this.a.xV();
                        return;
                    }
                    C2271821DpJ.LJ().log(6, "VisionSearchHelper", "进入识图界面失败，data为空");
                    this.a.xV();
                }
            }
        });
        visionSearchViewModel.a.setValue(new C2269661Dlp(strLIZ, sessionId));
        this.n = SystemClock.elapsedRealtime();
        VisionSearchSharedViewModel visionSearchSharedViewModelWV = wV();
        C2271791DpG c2271791DpG2 = new C2271791DpG(strLIZ, j, sessionId, iLIZ, iLIZIZ, str);
        visionSearchSharedViewModelWV.getClass();
        visionSearchSharedViewModelWV.f = c2271791DpG2;
        C2271791DpG c2271791DpG3 = wV().f;
        if (c2271791DpG3 != null) {
            c2271791DpG = c2271791DpG3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("sharedConfig");
        }
        C2271821DpJ.LJ().log(4, "VisionSearchHelper", c2271791DpG.toString());
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void uV(String str) {
        this.f11959m = true;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.l;
        C1334550kiw c1334550kiw = wV().c;
        if (c1334550kiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("visionSearchStartParam");
            c1334550kiw = null;
        }
        String str2 = wV().d;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionId");
            str2 = null;
        }
        C2271771DpE.LIZ(c1334550kiw, str2, this.h, str, jCurrentTimeMillis);
        zz();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(final View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC1334560kix interfaceC1334560kix = null;
        if (bundle != null) {
            try {
                hideFragment();
                InterfaceC1334560kix interfaceC1334560kix2 = o;
                if (interfaceC1334560kix2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enterVisionSearch");
                } else {
                    interfaceC1334560kix = interfaceC1334560kix2;
                }
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                interfaceC1334560kix.LIZLLL((FragmentActivity) context, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rel9.ui.fra.rel15", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            C2271431Dog.LIZIZ();
            C2271821DpJ.LJIIJJI = false;
        } else {
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            Intrinsics.checkNotNullParameter(context2, "<this>");
            C2271861DpN.LIZIZ(context2).getSecond().intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.iv_close), new ACListenerS40S0100000_2(this, 3634));
            ((ImageView) _$_findCachedViewById(R.id.iv_close)).setVisibility(0);
            View view_$_findCachedViewById = _$_findCachedViewById(R.id._4s__res_0x7f0ac7b1);
            ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id._4s__res_0x7f0ac7b1).getLayoutParams();
            layoutParams.height = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById, layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._4s__res_0x7f0ac7b1), new ACListenerS40S0100000_2(this, 3635));
            vV().r = new AbstractC1228810hyO() { // from class: X.1DpC
                public boolean LIZ = true;
                public float LIZIZ;

                @Override // X.AbstractC1228810hyO
                public final void LIZ(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (this.LIZ && f >= 0.0f) {
                        this.LIZ = false;
                    }
                    float f2 = (1.4285715f * f) - 0.42857143f;
                    C2271741DpB c2271741DpB = this.LIZJ.j;
                    if (c2271741DpB != null) {
                        c2271741DpB.vV(f, f2, false);
                    }
                    this.LIZIZ = f;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
                @Override // X.AbstractC1228810hyO
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(android.view.View r12, int r13) {
                    /*
                        r11 = this;
                        java.lang.String r0 = "bottomSheet"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                        com.ss.android.ugc.aweme.relatedsearch.ui.fragment.RelatedSearchFragment r0 = r11.LIZJ
                        com.ss.android.ugc.aweme.visionsearch.model.viewmodel.VisionSearchSharedViewModel r0 = r0.wV()
                        r0.a = r13
                        r0 = 5
                        r4 = 0
                        r3 = 0
                        if (r13 == r0) goto L22
                        r0 = 2
                        if (r13 != r0) goto L90
                        float r1 = r11.LIZIZ
                        r0 = 1060320051(0x3f333333, float:0.7)
                        int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                        if (r0 > 0) goto L90
                        int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                        if (r0 <= 0) goto L90
                    L22:
                        com.ss.android.ugc.aweme.relatedsearch.ui.fragment.RelatedSearchFragment r0 = r11.LIZJ
                        boolean r0 = r0.f11959m
                        r2 = 0
                        if (r0 != 0) goto L59
                        long r9 = java.lang.System.currentTimeMillis()
                        com.ss.android.ugc.aweme.relatedsearch.ui.fragment.RelatedSearchFragment r5 = r11.LIZJ
                        long r0 = r5.l
                        long r9 = r9 - r0
                        com.ss.android.ugc.aweme.visionsearch.model.viewmodel.VisionSearchSharedViewModel r0 = r5.wV()
                        X.0kiw r5 = r0.c
                        if (r5 != 0) goto L40
                        java.lang.String r0 = "visionSearchStartParam"
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                        r5 = r2
                    L40:
                        com.ss.android.ugc.aweme.relatedsearch.ui.fragment.RelatedSearchFragment r0 = r11.LIZJ
                        com.ss.android.ugc.aweme.visionsearch.model.viewmodel.VisionSearchSharedViewModel r0 = r0.wV()
                        java.lang.String r6 = r0.d
                        if (r6 != 0) goto L50
                        java.lang.String r0 = "sessionId"
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                        r6 = r2
                    L50:
                        com.ss.android.ugc.aweme.relatedsearch.ui.fragment.RelatedSearchFragment r0 = r11.LIZJ
                        java.lang.String r7 = r0.h
                        java.lang.String r8 = "click_close_slide"
                        X.C2271771DpE.LIZ(r5, r6, r7, r8, r9)
                    L59:
                        com.ss.android.ugc.aweme.relatedsearch.ui.fragment.RelatedSearchFragment r0 = r11.LIZJ
                        androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
                        if (r0 == 0) goto L90
                        com.ss.android.ugc.aweme.relatedsearch.ui.fragment.RelatedSearchFragment r1 = r11.LIZJ
                        r1.hideFragment()     // Catch: java.lang.Throwable -> L7c
                        X.0kix r0 = com.ss.android.ugc.aweme.relatedsearch.ui.fragment.RelatedSearchFragment.o     // Catch: java.lang.Throwable -> L7c
                        if (r0 != 0) goto L7a
                        java.lang.String r0 = "enterVisionSearch"
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)     // Catch: java.lang.Throwable -> L7c
                    L6f:
                        androidx.fragment.app.FragmentActivity r0 = r1.getActivity()     // Catch: java.lang.Throwable -> L7c
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L7c
                        r2.LIZLLL(r0, r3)     // Catch: java.lang.Throwable -> L7c
                        goto L8b
                    L7a:
                        r2 = r0
                        goto L6f
                    L7c:
                        r6 = move-exception
                        java.lang.String r5 = "c.s.a.u.aw.rel9.ui.fra.RelatedSearchFragment$initBottom$1"
                        java.lang.String r2 = "osta1cha1"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r2, r1, r0)
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r6)
                    L8b:
                        X.C2271431Dog.LIZIZ()
                        X.C2271821DpJ.LJIIJJI = r3
                    L90:
                        com.ss.android.ugc.aweme.relatedsearch.ui.fragment.RelatedSearchFragment r0 = r11.LIZJ
                        X.1DpB r2 = r0.j
                        if (r2 == 0) goto Lac
                        r2.f = r13
                        boolean r0 = r2.r
                        if (r0 == 0) goto Lac
                        r0 = 4
                        if (r13 != r0) goto La2
                        r2.vV(r4, r4, r3)
                    La2:
                        int r1 = r2.f
                        r0 = 3
                        if (r1 != r0) goto Lac
                        r0 = 1065353216(0x3f800000, float:1.0)
                        r2.vV(r0, r0, r3)
                    Lac:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2271751DpC.LIZIZ(android.view.View, int):void");
                }
            };
            vV().setPeekHeight((int) C292320BRb.LIZ(getContext(), 250.0f));
            vV().h = true;
            vV().setState(5);
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3);
            int iLIZ = C2271861DpN.LIZ(context3);
            Context context4 = getContext();
            Intrinsics.checkNotNull(context4);
            int iIntValue = C2271861DpN.LIZIZ(context4).getSecond().intValue();
            if (iLIZ != 0) {
                View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.wdi);
                ViewGroup.LayoutParams layoutParams2 = _$_findCachedViewById(R.id.wdi).getLayoutParams();
                layoutParams2.height = iLIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, layoutParams2);
                View view_$_findCachedViewById3 = _$_findCachedViewById(R.id._4s__res_0x7f0ac7b1);
                ViewGroup.LayoutParams layoutParams3 = _$_findCachedViewById(R.id._4s__res_0x7f0ac7b1).getLayoutParams();
                layoutParams3.height = iIntValue - iLIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById3, layoutParams3);
            }
            InterfaceC2271391Doc interfaceC2271391DocLJ = C2271821DpJ.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ScreenHeight = ");
            sb.append(iIntValue);
            interfaceC2271391DocLJ.log(4, "RelatedSearchFragment", StringBuilderCache.release(sb));
            InterfaceC2271391Doc interfaceC2271391DocLJ2 = C2271821DpJ.LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("BottomExpandHeight = ");
            sb2.append(iLIZ);
            interfaceC2271391DocLJ2.log(4, "RelatedSearchFragment", StringBuilderCache.release(sb2));
            InterfaceC2271391Doc interfaceC2271391DocLJ3 = C2271821DpJ.LJ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("BottomPeekHeight = ");
            sb3.append(0);
            interfaceC2271391DocLJ3.log(4, "RelatedSearchFragment", StringBuilderCache.release(sb3));
            InterfaceC2271391Doc interfaceC2271391DocLJ4 = C2271821DpJ.LJ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("VirtualBarHeight = ");
            sb4.append(C2271821DpJ.LIZJ().LIZ());
            interfaceC2271391DocLJ4.log(4, "RelatedSearchFragment", StringBuilderCache.release(sb4));
            ((DmtTextLoadingLayout) _$_findCachedViewById(R.id.ga__res_0x7f0a2d33)).setBoxViewBackground(null);
            TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.root_view), new Runnable() { // from class: X.1DpQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (view == null) {
                        return;
                    }
                    RelatedSearchFragment relatedSearchFragment = this;
                    InterfaceC1334560kix interfaceC1334560kix3 = RelatedSearchFragment.o;
                    relatedSearchFragment.vV().setState(3);
                }
            });
            zV();
        }
        Context context5 = getContext();
        Intrinsics.checkNotNull(context5, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        VisionSearchSharedViewModel.g = context5.hashCode();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12a9, viewGroup, false);
    }
}
