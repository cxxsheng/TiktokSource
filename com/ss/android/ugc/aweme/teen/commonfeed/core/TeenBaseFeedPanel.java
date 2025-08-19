package com.ss.android.ugc.aweme.teen.commonfeed.core;

import X.AbstractC1304120jvr;
import X.AbstractC1305930jym;
import X.AbstractC1979207iN;
import X.C0XUE;
import X.C1239470iFa;
import X.C1295300jhd;
import X.C1298460jmj;
import X.C1304300jw9;
import X.C1304650jwi;
import X.C1305070jxO;
import X.C1305310jxm;
import X.C1305840jyd;
import X.C1305870jyg;
import X.C1305940jyn;
import X.C1308400k2l;
import X.C1308860k3V;
import X.C1309370k4K;
import X.C1309880k59;
import X.C1311970k8W;
import X.C14HE;
import X.C782950Ugk;
import X.C870110Xy2;
import X.C895903Vi;
import X.C920003bv;
import X.InterfaceC1304110jvq;
import X.InterfaceC1306000jyt;
import X.InterfaceC1308480k2t;
import X.InterfaceC1978907iK;
import Y.AObjectS165S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.abtest.TeenEnableAutoPlayExperiment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenBottomTabTransParentEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParamsKt;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.player.TeenPlayerImpl;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenSharedVideoStateVM;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public abstract class TeenBaseFeedPanel extends AbstractC1979207iN implements InterfaceC1304110jvq, InterfaceC1978907iK {
    public static String r;
    public static boolean s;

    /* renamed from: t, reason: collision with root package name */
    public static String f12909t;
    public MobParams a;
    public final int b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public FeedSwipeRefreshLayout h;
    public LoadMoreFrameLayout i;
    public VerticalViewPager j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12910m;
    public InterfaceC1306000jyt n;
    public boolean o;
    public final C1308400k2l p;
    public final C870110Xy2 q;

    public TeenBaseFeedPanel() {
        this(0, 3);
    }

    public boolean LLIFFJFJJ() {
        return false;
    }

    public abstract AbstractC1304120jvr LLILL(TeenAmeBaseFragment teenAmeBaseFragment);

    public abstract void LLILLIZIL(boolean z, Aweme aweme, Aweme aweme2);

    public void LLILLJJLI(Aweme aweme, Aweme aweme2, int i, Boolean bool) {
    }

    @Override // X.AbstractC1979207iN
    public final void initPanel() {
    }

    @Override // X.AbstractC1979207iN, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public boolean isRegisterEventBus() {
        return true;
    }

    public final View LLIIII() {
        View view = this.l;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomSpace");
        return null;
    }

    public final AbstractC1305930jym LLIIIZ() {
        return (AbstractC1305930jym) this.f12910m.getValue();
    }

    public final AbstractC1304120jvr LLIIJI() {
        return (AbstractC1304120jvr) this.g.getValue();
    }

    public final TeenSharedVideoStateVM LLIIJLIL() {
        return (TeenSharedVideoStateVM) this.f.getValue();
    }

    public C1304650jwi LLIILII() {
        return (C1304650jwi) this.c.getValue();
    }

    public final C1305840jyd LLIILZL() {
        return (C1305840jyd) this.d.getValue();
    }

    public final VerticalViewPager LLIIZ() {
        VerticalViewPager verticalViewPager = this.j;
        if (verticalViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            return null;
        }
        return verticalViewPager;
    }

    public AbstractC1305930jym LLILII() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Fragment fragment = getFragment();
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        return new C1305940jyn(context, fragment, this.a, this.p, this.b);
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        C1305840jyd c1305840jydLLIILZL;
        InterfaceC1308480k2t interfaceC1308480k2t;
        TeenSharedVideoStateVM teenSharedVideoStateVMLLIIJLIL = LLIIJLIL();
        if (teenSharedVideoStateVMLLIIJLIL != null && !teenSharedVideoStateVMLLIIJLIL.c && (c1305840jydLLIILZL = LLIILZL()) != null && (interfaceC1308480k2t = c1305840jydLLIILZL.a) != null) {
            interfaceC1308480k2t.stop();
        }
        super.onDestroy();
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onResume() {
        super.onResume();
        VerticalViewPager verticalViewPager = this.j;
        View view = null;
        if (verticalViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            verticalViewPager = null;
        }
        View view2 = this.k;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topSpace");
        } else {
            view = view2;
        }
        C14HE.LIZ(verticalViewPager, view, LLIIII(), getActivity(), this);
    }

    public final InterfaceC1306000jyt LLIIIL() {
        InterfaceC1306000jyt interfaceC1306000jyt;
        VerticalViewPager verticalViewPager = this.j;
        if (verticalViewPager == null) {
            return null;
        }
        if (LLFZ(verticalViewPager.getCurrentItem(), this.n)) {
            return this.n;
        }
        VerticalViewPager verticalViewPager2 = this.j;
        if (verticalViewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            verticalViewPager2 = null;
        }
        for (int childCount = verticalViewPager2.getChildCount() - 1; -1 < childCount; childCount--) {
            VerticalViewPager verticalViewPager3 = this.j;
            if (verticalViewPager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                verticalViewPager3 = null;
            }
            Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(verticalViewPager3, childCount).getTag(R.id.z7n);
            if (tag instanceof InterfaceC1306000jyt) {
                interfaceC1306000jyt = (InterfaceC1306000jyt) tag;
            } else {
                interfaceC1306000jyt = null;
            }
            VerticalViewPager verticalViewPager4 = this.j;
            if (verticalViewPager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                verticalViewPager4 = null;
            }
            if (LLFZ(verticalViewPager4.getCurrentItem(), interfaceC1306000jyt)) {
                return interfaceC1306000jyt;
            }
        }
        return null;
    }

    public void LLIL() {
        MutableLiveData<List<Aweme>> mutableLiveData;
        List<Aweme> value;
        C1305840jyd c1305840jydLLIILZL = LLIILZL();
        if (c1305840jydLLIILZL != null && c1305840jydLLIILZL.c == 0) {
            this.o = true;
        }
        C1304650jwi c1304650jwiLLIILII = LLIILII();
        if (c1304650jwiLLIILII != null && (mutableLiveData = c1304650jwiLLIILII.a) != null && (value = mutableLiveData.getValue()) != null) {
            LLIIIZ().setData(CollectionsKt___CollectionsKt.toList(value));
        }
        C1305840jyd c1305840jydLLIILZL2 = LLIILZL();
        if (c1305840jydLLIILZL2 != null && c1305840jydLLIILZL2.c == 0) {
            EventBusWrapper.post(new C1304300jw9(this.b));
            return;
        }
        VerticalViewPager verticalViewPager = this.j;
        if (verticalViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            verticalViewPager = null;
        }
        verticalViewPager.w = false;
        verticalViewPager.LJJII(0, false, false, 0);
    }

    @Override // X.InterfaceC1978907iK
    public final void onAdapterFinish() {
        InterfaceC1306000jyt interfaceC1306000jyt;
        VerticalViewPager verticalViewPager = this.j;
        if (verticalViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            verticalViewPager = null;
        }
        for (int childCount = verticalViewPager.getChildCount() - 1; -1 < childCount; childCount--) {
            VerticalViewPager verticalViewPager2 = this.j;
            if (verticalViewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                verticalViewPager2 = null;
            }
            Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(verticalViewPager2, childCount).getTag(R.id.z7n);
            if ((tag instanceof InterfaceC1306000jyt) && (interfaceC1306000jyt = (InterfaceC1306000jyt) tag) != null) {
                interfaceC1306000jyt.LIZJ();
            }
        }
        int i = C14HE.LJIIL;
        EventBusWrapper.post(new TeenBottomTabTransParentEvent(!C920003bv.LIZ.LJIIIIZZ));
    }

    @Override // X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onDestroyView() {
        InterfaceC1306000jyt interfaceC1306000jyt;
        super.onDestroyView();
        VerticalViewPager verticalViewPager = this.j;
        if (verticalViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            verticalViewPager = null;
        }
        for (int childCount = verticalViewPager.getChildCount() - 1; -1 < childCount; childCount--) {
            VerticalViewPager verticalViewPager2 = this.j;
            if (verticalViewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                verticalViewPager2 = null;
            }
            Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(verticalViewPager2, childCount).getTag(R.id.z7n);
            if ((tag instanceof InterfaceC1306000jyt) && (interfaceC1306000jyt = (InterfaceC1306000jyt) tag) != null) {
                interfaceC1306000jyt.unBind();
            }
        }
        AbstractC1304120jvr abstractC1304120jvrLLIIJI = LLIIJI();
        if (abstractC1304120jvrLLIIJI != null) {
            abstractC1304120jvrLLIIJI.LIZJ();
        }
    }

    public final void LLI(ViewPager.OnPageChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        VerticalViewPager verticalViewPager = this.j;
        if (verticalViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            verticalViewPager = null;
        }
        verticalViewPager.LJFF(listener);
    }

    public void handlePageResume(boolean z) {
        InterfaceC1308480k2t interfaceC1308480k2t;
        C1305840jyd c1305840jydLLIILZL = LLIILZL();
        if (c1305840jydLLIILZL != null && (interfaceC1308480k2t = c1305840jydLLIILZL.a) != null) {
            interfaceC1308480k2t.resume();
        }
        InterfaceC1306000jyt interfaceC1306000jytLLIIIL = LLIIIL();
        if (interfaceC1306000jytLLIIIL != null) {
            interfaceC1306000jytLLIIIL.handlePageResume();
        }
    }

    public Aweme LJLLI(String str) {
        Aweme aweme;
        InterfaceC1306000jyt interfaceC1306000jyt;
        VerticalViewPager verticalViewPager = this.j;
        if (verticalViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            verticalViewPager = null;
        }
        int childCount = verticalViewPager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            VerticalViewPager verticalViewPager2 = this.j;
            if (verticalViewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                verticalViewPager2 = null;
            }
            Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(verticalViewPager2, i).getTag(R.id.z7n);
            if ((tag instanceof InterfaceC1306000jyt) && (interfaceC1306000jyt = (InterfaceC1306000jyt) tag) != null) {
                aweme = interfaceC1306000jyt.getAweme();
            } else {
                aweme = null;
            }
            if (C1309370k4K.LIZJ(aweme, str)) {
                return aweme;
            }
        }
        return null;
    }

    public void LLII(int i) {
        C1304650jwi c1304650jwiLLIILII;
        MutableLiveData<Boolean> mutableLiveData;
        int count = LLIIIZ().getCount();
        if (((i == count - 1 && count <= 3) || i == count - 3) && (c1304650jwiLLIILII = LLIILII()) != null && (mutableLiveData = c1304650jwiLLIILII.i) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1308400k2l c1308400k2l = this.p;
        Context context = getContext();
        c1308400k2l.getClass();
        try {
            UIUtils.getStatusBarHeight(context);
            ScreenUtils.getNavigationBarHeight();
            C1308400k2l.LIZ(context);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ut.fee242", "inscrmet2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onChangeCollectEvent(C1305070jxO event) {
        Integer numValueOf;
        Aweme next;
        long collectCount;
        AwemeStatistics statistics;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        AbstractC1305930jym abstractC1305930jymLLIIIZ = LLIIIZ();
        abstractC1305930jymLLIIIZ.getClass();
        Iterator<Aweme> it = abstractC1305930jymLLIIIZ.a.iterator();
        while (true) {
            numValueOf = null;
            if (it.hasNext()) {
                next = it.next();
                String aid2 = next.getAid();
                Aweme aweme = event.LIZ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(aid2, aid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Aweme aweme2 = next;
        if (!Intrinsics.areEqual(event.LIZ, aweme2) && aweme2 != null) {
            Aweme aweme3 = event.LIZ;
            if (aweme3 != null) {
                numValueOf = Integer.valueOf(aweme3.getCollectStatus());
            }
            Intrinsics.checkNotNull(numValueOf);
            aweme2.teenCollectStatus = numValueOf.intValue();
            AwemeStatistics statistics2 = aweme2.getStatistics();
            if (statistics2 != null) {
                Aweme aweme4 = event.LIZ;
                if (aweme4 != null && (statistics = aweme4.getStatistics()) != null) {
                    collectCount = statistics.getCollectCount();
                } else {
                    collectCount = 0;
                }
                statistics2.setCollectCount(collectCount);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLILLL(int r8) {
        /*
            r7 = this;
            X.0jwi r0 = r7.LLIILII()
            if (r0 == 0) goto L11
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r0.l
            if (r1 == 0) goto L11
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            r1.setValue(r0)
        L11:
            X.0jyt r4 = r7.LLIIIL()
            java.lang.String r6 = ""
            if (r4 == 0) goto L25
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getAweme()
            if (r0 == 0) goto L25
            java.lang.String r5 = r0.getAid()
            if (r5 != 0) goto L26
        L25:
            r5 = r6
        L26:
            X.0jyd r0 = r7.LLIILZL()
            if (r0 == 0) goto L8d
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.d
            if (r0 == 0) goto L8d
            java.lang.Object r3 = r0.getValue()
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = (com.ss.android.ugc.aweme.feed.model.Aweme) r3
            if (r3 == 0) goto L3e
            java.lang.String r2 = r3.getAid()
            if (r2 != 0) goto L3f
        L3e:
            r2 = r6
        L3f:
            X.0jym r0 = r7.LLIIIZ()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getItem(r8)
            if (r1 == 0) goto L50
            java.lang.String r0 = r1.getAid()
            if (r0 == 0) goto L50
            r6 = r0
        L50:
            boolean r0 = android.text.TextUtils.equals(r2, r6)
            if (r0 != 0) goto L89
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r0 == 0) goto L89
            X.0jyd r0 = r7.LLIILZL()
            if (r0 == 0) goto L64
            r0.b = r3
        L64:
            X.0jyd r0 = r7.LLIILZL()
            if (r0 == 0) goto L6c
            r0.c = r8
        L6c:
            X.0jyd r0 = r7.LLIILZL()
            if (r0 == 0) goto L79
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.d
            if (r0 == 0) goto L79
            r0.setValue(r1)
        L79:
            X.0jyt r0 = r7.n
            if (r4 == r0) goto L84
            if (r0 == 0) goto L82
            r0.onViewHolderUnSelected()
        L82:
            r7.n = r4
        L84:
            if (r4 == 0) goto L89
            r4.onViewHolderSelected(r8)
        L89:
            r7.LLII(r8)
            return
        L8d:
            r3 = 0
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel.LLILLL(int):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDislikeAwemeEvent(C1305310jxm event) {
        Aweme aweme;
        final int i;
        MutableLiveData<List<Aweme>> mutableLiveData;
        List<Aweme> value;
        InterfaceC1308480k2t interfaceC1308480k2t;
        MutableLiveData<List<Aweme>> mutableLiveData2;
        List<Aweme> value2;
        InterfaceC1308480k2t interfaceC1308480k2t2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.equals(this.a.getEnterFrom(), event.LIZIZ) || (aweme = event.LIZ) == null) {
            return;
        }
        VerticalViewPager verticalViewPager = null;
        if (this.b != 4) {
            C1305840jyd c1305840jydLLIILZL = LLIILZL();
            if (c1305840jydLLIILZL != null && (interfaceC1308480k2t2 = c1305840jydLLIILZL.a) != null) {
                interfaceC1308480k2t2.pause();
            }
            AbstractC1305930jym abstractC1305930jymLLIIIZ = LLIIIZ();
            abstractC1305930jymLLIIIZ.a.remove(aweme);
            abstractC1305930jymLLIIIZ.notifyDataSetChanged();
            C1304650jwi c1304650jwiLLIILII = LLIILII();
            if (c1304650jwiLLIILII != null && (mutableLiveData2 = c1304650jwiLLIILII.a) != null && (value2 = mutableLiveData2.getValue()) != null) {
                value2.remove(aweme);
            }
            VerticalViewPager verticalViewPager2 = this.j;
            if (verticalViewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            } else {
                verticalViewPager = verticalViewPager2;
            }
            TimonTransmit.android_view_View_postDelayed(verticalViewPager, new Runnable() { // from class: X.0jw8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i2;
                    FragmentActivity fragmentActivity;
                    MutableLiveData<Aweme> mutableLiveData3;
                    TeenBaseFeedPanel teenBaseFeedPanel = this.a;
                    C1305840jyd c1305840jydLLIILZL2 = teenBaseFeedPanel.LLIILZL();
                    if (c1305840jydLLIILZL2 != null) {
                        i2 = c1305840jydLLIILZL2.c;
                    } else {
                        i2 = 0;
                    }
                    teenBaseFeedPanel.LLILLL(i2);
                    C1305840jyd c1305840jydLLIILZL3 = this.a.LLIILZL();
                    Aweme value3 = null;
                    if (c1305840jydLLIILZL3 != null && (mutableLiveData3 = c1305840jydLLIILZL3.d) != null) {
                        value3 = mutableLiveData3.getValue();
                    }
                    TeenBaseFeedPanel teenBaseFeedPanel2 = this.a;
                    if (value3 == null) {
                        teenBaseFeedPanel2.getClass();
                    } else {
                        Activity activity = teenBaseFeedPanel2.getActivity();
                        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
                            ScrollSwitchViewModel.Companion.get(fragmentActivity).setAwemeInfo(value3);
                        }
                    }
                    EventBusWrapper.post(new C1304300jw9(this.a.b));
                }
            }, 100L);
            return;
        }
        C1305840jyd c1305840jydLLIILZL2 = LLIILZL();
        if (c1305840jydLLIILZL2 != null) {
            i = c1305840jydLLIILZL2.c;
        } else {
            i = 0;
        }
        C1304650jwi c1304650jwiLLIILII2 = LLIILII();
        if (c1304650jwiLLIILII2 == null || (mutableLiveData = c1304650jwiLLIILII2.a) == null || (value = mutableLiveData.getValue()) == null || value.size() <= 0) {
            return;
        }
        VerticalViewPager verticalViewPager3 = this.j;
        if (verticalViewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            verticalViewPager3 = null;
        }
        if (i >= verticalViewPager3.getAdapter().getCount() - 1) {
            return;
        }
        C1305840jyd c1305840jydLLIILZL3 = LLIILZL();
        if (c1305840jydLLIILZL3 != null && (interfaceC1308480k2t = c1305840jydLLIILZL3.a) != null) {
            interfaceC1308480k2t.pause();
        }
        VerticalViewPager verticalViewPager4 = this.j;
        if (verticalViewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            verticalViewPager = verticalViewPager4;
        }
        TimonTransmit.android_view_View_postDelayed(verticalViewPager, new Runnable() { // from class: X.0jye
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VerticalViewPager verticalViewPager5 = this.a.j;
                if (verticalViewPager5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    verticalViewPager5 = null;
                }
                verticalViewPager5.setCurrentItem(i + 1);
            }
        }, 100L);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi event) {
        int i;
        String hotId;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            if (TextUtils.equals("videoReportSuccess", JSONObjectProtectorUtils.getString(event.LIZIZ, "eventName"))) {
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(event.LIZIZ, "data");
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                String string = JSONObjectProtectorUtils.getString(jSONObject, "object_id");
                C1305840jyd c1305840jydLLIILZL = LLIILZL();
                if (c1305840jydLLIILZL != null) {
                    i = c1305840jydLLIILZL.c;
                } else {
                    i = 0;
                }
                Aweme item = LLIIIZ().getItem(i);
                if (item != null && TextUtils.equals(item.getAid(), string)) {
                    final int i2 = i + 1;
                    String title = null;
                    if (LLIIIZ().getCount() > i2) {
                        VerticalViewPager verticalViewPager = this.j;
                        if (verticalViewPager == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                            verticalViewPager = null;
                        }
                        TimonTransmit.android_view_View_post(verticalViewPager, new Runnable() { // from class: X.0jyf
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                VerticalViewPager verticalViewPager2 = this.a.j;
                                if (verticalViewPager2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                                    verticalViewPager2 = null;
                                }
                                verticalViewPager2.setCurrentItem(i2);
                            }
                        });
                    }
                    String str = this.a.getExtraMob().get("is_fullscreen");
                    if (str == null) {
                        str = ProfileManager.VERSION;
                    }
                    if (!Intrinsics.areEqual(r, this.a.getEnterFrom())) {
                        return;
                    }
                    if ((s && this.b != 2) || !Intrinsics.areEqual(f12909t, str)) {
                        return;
                    }
                    C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("group_id", item.getAid());
                    eventMapBuilderNewBuilder.appendParam("author_id", item.getAuthorUid());
                    eventMapBuilderNewBuilder.appendParam("enter_from", this.a.getEnterFrom());
                    TeenHotSpot teenHotSpot = item.teenHotSpot;
                    if (teenHotSpot != null) {
                        hotId = teenHotSpot.getHotId();
                    } else {
                        hotId = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("trending_topic_id", hotId);
                    TeenHotSpot teenHotSpot2 = item.teenHotSpot;
                    if (teenHotSpot2 != null) {
                        title = teenHotSpot2.getTitle();
                    }
                    eventMapBuilderNewBuilder.appendParam("trending_topic_name", title);
                    eventMapBuilderNewBuilder.appendParam("is_fullscreen", str);
                    eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.a.getExtraMob());
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    c1298460jmj.onEvent("teen_report_submit", mapBuilder);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.co.tee35", "ojsbrocase", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TeenBaseFeedPanel(int i, int i2) {
        MobParams empty_mob_params;
        if ((i2 & 1) != 0) {
            empty_mob_params = MobParamsKt.getEMPTY_MOB_PARAMS();
        } else {
            empty_mob_params = null;
        }
        this(empty_mob_params, (i2 & 2) != 0 ? 0 : i);
    }

    public final boolean LLFZ(int i, InterfaceC1306000jyt interfaceC1306000jyt) {
        String aid;
        Aweme aweme;
        String aid2;
        Aweme item = LLIIIZ().getItem(i);
        String str = "";
        if (item == null || (aid = item.getAid()) == null) {
            aid = "";
        }
        if (interfaceC1306000jyt != null && (aweme = interfaceC1306000jyt.getAweme()) != null && (aid2 = aweme.getAid()) != null) {
            str = aid2;
        }
        return Intrinsics.areEqual(aid, str);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.0Xy2] */
    public TeenBaseFeedPanel(MobParams mobParams, int i) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.a = mobParams;
        this.b = i;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 704));
        this.d = C0XUE.LIZJ(C1305840jyd.class, new ALambdaS858S0100000_27(this, 222));
        this.e = C0XUE.LIZJ(C782950Ugk.class, new ALambdaS859S0100000_28(this, 699));
        this.f = UiExtKt.LJJI(new ALambdaS858S0100000_27(this, 221));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 703));
        this.f12910m = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 700));
        this.o = true;
        this.p = new C1308400k2l();
        this.q = new OnUIPlayListener() { // from class: X.0Xy2
            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i2) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i2, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i2, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i2) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i2) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepare(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i2, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i2, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i2, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str, i2, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i2) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i2, int i3) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i2, i3);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str) {
                if (str != null) {
                    LIZ(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
                if (str != null) {
                    LIZ(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str) {
                if (str != null && C870360XyR.LIZ == 0) {
                    C870360XyR.LIZIZ = str;
                    C870360XyR.LIZ = SystemClock.elapsedRealtime();
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str) {
                if (str != null && C870360XyR.LIZ == 0) {
                    C870360XyR.LIZIZ = str;
                    C870360XyR.LIZ = SystemClock.elapsedRealtime();
                }
            }

            public static void LIZ(String sourceId) {
                int i2;
                Intrinsics.checkNotNullParameter(sourceId, "sourceId");
                if (C870360XyR.LIZ != 0) {
                    int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - C870360XyR.LIZ);
                    if (iElapsedRealtime <= 0) {
                        i2 = 0;
                    } else {
                        i2 = iElapsedRealtime / 1000;
                    }
                    C870360XyR.LIZ = 0L;
                    if (i2 >= 5) {
                        C870360XyR.LIZ(sourceId);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayFailed(String str, MediaError mediaError) {
                if (str != null) {
                    LIZ(str);
                }
            }
        };
    }

    @Override // X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onViewCreated(View view, Bundle bundle) {
        InterfaceC1308480k2t interfaceC1308480k2t;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3;
        MutableLiveData<Integer> mutableLiveData4;
        MutableLiveData<Integer> mutableLiveData5;
        super.onViewCreated(view, bundle);
        if (view == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = (FeedSwipeRefreshLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(feedSwipeRefreshLayout, "<set-?>");
        this.h = feedSwipeRefreshLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie__res_0x7f0a3a5a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = (LoadMoreFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ifb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = (VerticalViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ifa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iez);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        VerticalViewPager verticalViewPager = this.j;
        if (verticalViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            verticalViewPager = null;
        }
        verticalViewPager.setAdapter(LLIIIZ());
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        VerticalViewPager verticalViewPager2 = this.j;
        if (verticalViewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            verticalViewPager2 = null;
        }
        verticalViewPager2.LJFF(new ViewPager.OnPageChangeListener() { // from class: com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel$initViewPager$1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                MutableLiveData<Integer> mutableLiveData6;
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            booleanRef.element = true;
                        }
                    } else {
                        intRef.element = 1;
                        C1311970k8W c1311970k8W = C1311970k8W.a;
                        C1311970k8W.LIZ("drag_pager");
                    }
                } else {
                    intRef.element = 0;
                    booleanRef.element = false;
                    C1311970k8W c1311970k8W2 = C1311970k8W.a;
                    C1311970k8W.LJI("drag_pager");
                }
                C1305840jyd c1305840jydLLIILZL = this.LLIILZL();
                if (c1305840jydLLIILZL != null && (mutableLiveData6 = c1305840jydLLIILZL.e) != null) {
                    mutableLiveData6.postValue(Integer.valueOf(i));
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                int i2;
                boolean z;
                boolean zBooleanValue;
                boolean z2;
                int i3;
                int i4;
                String authorUid;
                String aid;
                String str;
                String str2;
                String str3;
                String authorUid2;
                String aid2;
                String str4;
                String str5;
                MutableLiveData<Integer> mutableLiveData6;
                Integer value;
                int i5;
                MutableLiveData<Aweme> mutableLiveData7;
                int i6;
                C1305840jyd c1305840jydLLIILZL = this.LLIILZL();
                boolean z3 = false;
                if (c1305840jydLLIILZL != null) {
                    i2 = c1305840jydLLIILZL.c;
                } else {
                    i2 = 0;
                }
                if (i >= i2) {
                    z = true;
                } else {
                    z = false;
                }
                Aweme item = this.LLIIIZ().getItem(i);
                Ref.IntRef intRef2 = intRef;
                if (intRef2.element == 0) {
                    if (booleanRef.element) {
                        i6 = 2;
                    } else {
                        i6 = 3;
                    }
                    intRef2.element = i6;
                }
                TeenBaseFeedPanel teenBaseFeedPanel = this;
                C1305840jyd c1305840jydLLIILZL2 = teenBaseFeedPanel.LLIILZL();
                Aweme value2 = null;
                if (c1305840jydLLIILZL2 != null && (mutableLiveData7 = c1305840jydLLIILZL2.d) != null) {
                    value2 = mutableLiveData7.getValue();
                }
                teenBaseFeedPanel.LLILLJJLI(value2, item, intRef.element, Boolean.valueOf(z));
                if (intRef.element == 1) {
                    TeenBaseFeedPanel teenBaseFeedPanel2 = this;
                    AbstractC1305930jym abstractC1305930jymLLIIIZ = teenBaseFeedPanel2.LLIIIZ();
                    C1305840jyd c1305840jydLLIILZL3 = this.LLIILZL();
                    if (c1305840jydLLIILZL3 != null) {
                        i5 = c1305840jydLLIILZL3.c;
                    } else {
                        i5 = 0;
                    }
                    teenBaseFeedPanel2.LLILLIZIL(z, abstractC1305930jymLLIIIZ.getItem(i5), item);
                }
                boolean z4 = C1239470iFa.LIZ;
                C1239470iFa.LIZJ(new ALambdaS553S0200000_28(this, item, 75));
                this.LLILLL(i);
                if (TeenEnableAutoPlayExperiment.LIZJ) {
                    TeenBaseFeedPanel teenBaseFeedPanel3 = this;
                    teenBaseFeedPanel3.getClass();
                    Boolean value3 = C1308860k3V.LIZ.getValue();
                    if (value3 != null) {
                        zBooleanValue = value3.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    int i7 = C1308860k3V.LIZIZ;
                    C1304650jwi c1304650jwiLLIILII = teenBaseFeedPanel3.LLIILII();
                    if (c1304650jwiLLIILII != null && (mutableLiveData6 = c1304650jwiLLIILII.l) != null && (value = mutableLiveData6.getValue()) != null && i7 == value.intValue()) {
                        z2 = true;
                        i3 = C1308860k3V.LIZJ + 1;
                    } else {
                        z2 = false;
                        i3 = 0;
                    }
                    C1308860k3V.LIZJ = i3;
                    if (z2 && C1308860k3V.LIZLLL) {
                        i4 = C1308860k3V.LJ + 1;
                    } else {
                        i4 = 0;
                    }
                    C1308860k3V.LJ = i4;
                    C1308860k3V.LIZLLL = true;
                    if (teenBaseFeedPanel3.getContext().getResources().getConfiguration().orientation == 2) {
                        z3 = true;
                    }
                    boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
                    String enterFrom = teenBaseFeedPanel3.a.getEnterFrom();
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    boolean zLIZ = C1295300jhd.LIZ();
                    String str6 = ProfileManager.VERSION;
                    if (zLIZ) {
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        if (item == null || (authorUid2 = item.getAuthorUid()) == null) {
                            authorUid2 = "";
                        }
                        eventMapBuilder.appendParam("author_id", authorUid2);
                        if (item == null || (aid2 = item.getAid()) == null) {
                            aid2 = "";
                        }
                        eventMapBuilder.appendParam("group_id", aid2);
                        eventMapBuilder.appendParam("enter_from", enterFrom);
                        if (!zBooleanValue) {
                            str4 = "0";
                        } else {
                            str4 = ProfileManager.VERSION;
                        }
                        eventMapBuilder.appendParam("is_auto_slide_on", str4);
                        eventMapBuilder.appendParam("no_action_cnt", String.valueOf(i4));
                        if (z3) {
                            str5 = ProfileManager.VERSION;
                        } else {
                            str5 = "2";
                        }
                        eventMapBuilder.appendParam("is_pad_landscape", str5);
                        if (!zIsTeenModeON) {
                            str6 = "0";
                        }
                        eventMapBuilder.appendParam("is_teen_mode", str6);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("autoslide_status", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.teen.commonfeed.auto.play.TeenAutoPlayMobHelper", "com.ss.android.ugc.aweme.teen.commonfeed.auto.play.TeenAutoPlayMobHelper", "mobAutoPlayStatus$teen_common_feed_release", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;ZZIIZZZ)V", "0");
                        return;
                    }
                    EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
                    if (item == null || (authorUid = item.getAuthorUid()) == null) {
                        authorUid = "";
                    }
                    eventMapBuilder2.appendParam("author_id", authorUid);
                    if (item == null || (aid = item.getAid()) == null) {
                        aid = "";
                    }
                    eventMapBuilder2.appendParam("group_id", aid);
                    if (!zBooleanValue) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    eventMapBuilder2.appendParam("is_auto_slide_on", str);
                    if (!z2) {
                        str2 = "0";
                    } else {
                        str2 = ProfileManager.VERSION;
                    }
                    eventMapBuilder2.appendParam("is_auto_slide", str2);
                    eventMapBuilder2.appendParam("no_action_cnt", String.valueOf(i4));
                    eventMapBuilder2.appendParam("auto_play_cnt", String.valueOf(i3));
                    eventMapBuilder2.appendParam("enter_from", enterFrom);
                    if (z) {
                        str3 = "up";
                    } else {
                        str3 = "down";
                    }
                    eventMapBuilder2.appendParam("slide_mode", str3);
                    if (!zIsTeenModeON) {
                        str6 = "0";
                    }
                    eventMapBuilder2.appendParam("is_teen_mode", str6);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("autoslide_status", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.teen.commonfeed.auto.play.TeenAutoPlayMobHelper", "com.ss.android.ugc.aweme.teen.commonfeed.auto.play.TeenAutoPlayMobHelper", "mobAutoPlayStatus$teen_common_feed_release", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;ZZIIZZZ)V", "0");
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                if (this.o && f == 0.0f && i2 == 0) {
                    onPageSelected(i);
                    this.o = false;
                }
            }
        });
        VerticalViewPager verticalViewPager3 = this.j;
        if (verticalViewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            verticalViewPager3 = null;
        }
        verticalViewPager3.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel$initViewPager$2
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (i == i5 && i2 == i6 && i4 == i8 && i3 == i7) {
                    return;
                }
                TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this.a, 701), AFLambdaS326S0000000_28.get$arr$(547));
            }
        });
        TeenLaunchTaskUtils.LIZ(new ALambdaS859S0100000_28(this, 702), AFLambdaS326S0000000_28.get$arr$(548));
        FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = this.h;
        if (feedSwipeRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            feedSwipeRefreshLayout2 = null;
        }
        VerticalViewPager verticalViewPager4 = this.j;
        if (verticalViewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            verticalViewPager4 = null;
        }
        feedSwipeRefreshLayout2.setViewPager(verticalViewPager4);
        LoadMoreFrameLayout loadMoreFrameLayout = this.i;
        if (loadMoreFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadMoreLayout");
            loadMoreFrameLayout = null;
        }
        loadMoreFrameLayout.LIZJ();
        LoadMoreFrameLayout loadMoreFrameLayout2 = this.i;
        if (loadMoreFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadMoreLayout");
            loadMoreFrameLayout2 = null;
        }
        VerticalViewPager verticalViewPager5 = this.j;
        if (verticalViewPager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            verticalViewPager5 = null;
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout3 = this.h;
        if (feedSwipeRefreshLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            feedSwipeRefreshLayout3 = null;
        }
        loadMoreFrameLayout2.b = verticalViewPager5;
        loadMoreFrameLayout2.c = feedSwipeRefreshLayout3;
        C1309880k59 c1309880k59 = C1305870jyg.LIZIZ;
        C1305870jyg.LIZIZ = null;
        if (c1309880k59 != null) {
            C1305840jyd c1305840jydLLIILZL = LLIILZL();
            if (c1305840jydLLIILZL != null) {
                InterfaceC1308480k2t teenPlayerImpl = c1309880k59.LIZ;
                if (teenPlayerImpl == null) {
                    InterfaceC1308480k2t.G1.getClass();
                    teenPlayerImpl = new TeenPlayerImpl();
                }
                c1305840jydLLIILZL.a = teenPlayerImpl;
            }
            TeenSharedVideoStateVM teenSharedVideoStateVMLLIIJLIL = LLIIJLIL();
            if (teenSharedVideoStateVMLLIIJLIL != null) {
                teenSharedVideoStateVMLLIIJLIL.Zk1(c1309880k59);
            }
        }
        C1304650jwi c1304650jwiLLIILII = LLIILII();
        if (c1304650jwiLLIILII != null && (mutableLiveData5 = c1304650jwiLLIILII.d) != null) {
            mutableLiveData5.observe(getFragment().getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 131));
        }
        C1304650jwi c1304650jwiLLIILII2 = LLIILII();
        if (c1304650jwiLLIILII2 != null && (mutableLiveData4 = c1304650jwiLLIILII2.e) != null) {
            mutableLiveData4.observe(getFragment().getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 132));
        }
        C1304650jwi c1304650jwiLLIILII3 = LLIILII();
        if (c1304650jwiLLIILII3 != null && (mutableLiveData3 = c1304650jwiLLIILII3.f) != null) {
            mutableLiveData3.observe(getFragment().getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 133));
        }
        C1304650jwi c1304650jwiLLIILII4 = LLIILII();
        if (c1304650jwiLLIILII4 != null && (mutableLiveData2 = c1304650jwiLLIILII4.f3141m) != null) {
            mutableLiveData2.observe(getFragment().getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 134));
        }
        C1304650jwi c1304650jwiLLIILII5 = LLIILII();
        if (c1304650jwiLLIILII5 != null && (mutableLiveData = c1304650jwiLLIILII5.n) != null) {
            mutableLiveData.observe(getFragment().getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 135));
        }
        AbstractC1304120jvr abstractC1304120jvrLLIIJI = LLIIJI();
        if (abstractC1304120jvrLLIIJI != null) {
            MobParams mobParams = this.a;
            Intrinsics.checkNotNullParameter(mobParams, "<set-?>");
            abstractC1304120jvrLLIIJI.LIZ = mobParams;
        }
        AbstractC1304120jvr abstractC1304120jvrLLIIJI2 = LLIIJI();
        if (abstractC1304120jvrLLIIJI2 != null) {
            abstractC1304120jvrLLIIJI2.LIZ(this);
        }
        C1305840jyd c1305840jydLLIILZL2 = LLIILZL();
        if (c1305840jydLLIILZL2 != null && (interfaceC1308480k2t = c1305840jydLLIILZL2.a) != null) {
            interfaceC1308480k2t.LIZ(this.q);
        }
    }
}
