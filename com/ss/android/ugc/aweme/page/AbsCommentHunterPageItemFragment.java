package com.ss.android.ugc.aweme.page;

import X.AbstractC1060640db9;
import X.AbstractC1077770e2m;
import X.C1077730e2i;
import X.C1077740e2j;
import X.C2322701FpB;
import Y.AConsumerS111S0100000_24;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public abstract class AbsCommentHunterPageItemFragment extends AbstractC1060640db9 {
    public HunterContainerView h;
    public ViewGroup j;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f11514m;
    public String n;
    public String o;
    public boolean p;
    public long q;
    public long r;
    public long s;
    public final HunterDynamicData k = new HunterDynamicData(null, null, null, null, null, null, null, null, 1023);

    /* renamed from: t, reason: collision with root package name */
    public final C2322701FpB f11515t = new IHunterAbility() { // from class: X.1FpB
        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final IAnnieXLifeCycle getAnnieXLifecycle() {
            return null;
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onDestroy() {
            IHunterAbility.DefaultImpls.onDestroy(this);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onJSRuntimeReady() {
            IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterAbility
        public final String getAbilityId() {
            return IHunterAbility.DefaultImpls.getAbilityId(this);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final IBulletLifeCycle getBulletLifecycle() {
            return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final IBulletPerfClient getBulletPerfClient() {
            return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterAbility
        public final List<View> getChildViews() {
            return IHunterAbility.DefaultImpls.getChildViews(this);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterBind(HunterContext hunterContext) {
            IHunterAbility.DefaultImpls.onHunterBind(this, hunterContext);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterBindEnd(HunterBindParams hunterBindParams) {
            IHunterAbility.DefaultImpls.onHunterBindEnd(this, hunterBindParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterBindStart(HunterBindParams hunterBindParams) {
            IHunterAbility.DefaultImpls.onHunterBindStart(this, hunterBindParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterCreateViewEnd(HunterCreateViewParams hunterCreateViewParams) {
            IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, hunterCreateViewParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams) {
            IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, hunterCreateViewParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterLoadEnd(HunterLoadParams hunterLoadParams) {
            IHunterAbility.DefaultImpls.onHunterLoadEnd(this, hunterLoadParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterLoadStart(HunterLoadParams hunterLoadParams) {
            IHunterAbility.DefaultImpls.onHunterLoadStart(this, hunterLoadParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        @Deprecated(message = "废弃，不建议使用")
        public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
            IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterProcessEnd(HunterProcessParams hunterProcessParams) {
            IHunterAbility.DefaultImpls.onHunterProcessEnd(this, hunterProcessParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterProcessStart(HunterProcessParams hunterProcessParams) {
            IHunterAbility.DefaultImpls.onHunterProcessStart(this, hunterProcessParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
            IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterProcessUri(IHunterUri iHunterUri) {
            IHunterAbility.DefaultImpls.onHunterProcessUri(this, iHunterUri);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterAbility
        public final void processRawSchema(IHunterUri iHunterUri) {
            IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        @Deprecated(message = "废弃，不建议使用")
        public final void LLIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterAbility
        public final boolean matchRules(HunterContext hunterContext) {
            return IHunterAbility.DefaultImpls.matchRules(this, hunterContext);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onLoadFail(Throwable th) throws JSONException {
            String groupId;
            AbsCommentHunterPageItemFragment absCommentHunterPageItemFragment = this.a;
            absCommentHunterPageItemFragment.p = false;
            int iUV = absCommentHunterPageItemFragment.uV();
            long jCurrentTimeMillis = System.currentTimeMillis();
            AbsCommentHunterPageItemFragment absCommentHunterPageItemFragment2 = this.a;
            long j = jCurrentTimeMillis - absCommentHunterPageItemFragment2.q;
            VideoCommentPageParam videoCommentPageParam = absCommentHunterPageItemFragment2.d;
            if (videoCommentPageParam != null) {
                groupId = videoCommentPageParam.getGroupId();
            } else {
                groupId = null;
            }
            C1077750e2k.LIZ(new C1077760e2l(iUV, j, groupId, null, null, null, null, null, "container_load_fail", 497));
            this.a.GV(false);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onLoadSuccess(String str) {
            IHunterAbility.DefaultImpls.onLoadSuccess(this, str);
            AbsCommentHunterPageItemFragment absCommentHunterPageItemFragment = this.a;
            absCommentHunterPageItemFragment.p = true;
            String str2 = absCommentHunterPageItemFragment.n;
            if (str2 != null && str2.length() > 0) {
                AbsCommentHunterPageItemFragment absCommentHunterPageItemFragment2 = this.a;
                HunterDynamicData hunterDynamicData = absCommentHunterPageItemFragment2.k;
                hunterDynamicData.LIZ = absCommentHunterPageItemFragment2.n;
                HunterContainerView hunterContainerView = absCommentHunterPageItemFragment2.h;
                if (hunterContainerView != null) {
                    hunterContainerView.LJIJI(hunterDynamicData);
                }
            }
        }
    };
    public final C1077730e2i u = new AbstractC1077770e2m() { // from class: X.0e2i
        {
            super(this.c, "comment2TabCountUpdate");
        }

        @Override // X.AbstractC1077770e2m
        public final void LIZ(Js2NativeEvent jsEvent) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params = jsEvent.getParams();
            if (params != null && (numValueOf = Integer.valueOf(XCollectionsKt.optInt(params, "count", -1))) != null && numValueOf.intValue() >= 0) {
                this.c.l = numValueOf.intValue();
                AbsCommentHunterPageItemFragment absCommentHunterPageItemFragment = this.c;
                ICommentListPageContainer iCommentListPageContainer = absCommentHunterPageItemFragment.g;
                if (iCommentListPageContainer != null) {
                    iCommentListPageContainer.Lo(absCommentHunterPageItemFragment);
                }
            }
        }
    };
    public final C1077740e2j v = new AbstractC1077770e2m() { // from class: X.0e2j
        {
            super(this.c, "comment2TabRenderFinish");
        }

        @Override // X.AbstractC1077770e2m
        public final void LIZ(Js2NativeEvent jsEvent) {
            String groupId;
            Long lValueOf;
            Long lValueOf2;
            Long lValueOf3;
            String strOptString;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            int iUV = this.c.uV();
            long jCurrentTimeMillis = System.currentTimeMillis();
            AbsCommentHunterPageItemFragment absCommentHunterPageItemFragment = this.c;
            long j = jCurrentTimeMillis - absCommentHunterPageItemFragment.q;
            long j2 = absCommentHunterPageItemFragment.r;
            long j3 = absCommentHunterPageItemFragment.s;
            VideoCommentPageParam videoCommentPageParam = absCommentHunterPageItemFragment.d;
            if (videoCommentPageParam != null) {
                groupId = videoCommentPageParam.getGroupId();
            } else {
                groupId = null;
            }
            if (jsEvent.getParams() != null) {
                lValueOf = Long.valueOf(XCollectionsKt.optInt(r1, "duration_lynxui", 0));
            } else {
                lValueOf = null;
            }
            if (jsEvent.getParams() != null) {
                lValueOf2 = Long.valueOf(XCollectionsKt.optInt(r1, "duration_lynxload", 0));
            } else {
                lValueOf2 = null;
            }
            if (jsEvent.getParams() != null) {
                lValueOf3 = Long.valueOf(XCollectionsKt.optInt(r1, "duration_dataconversion", 0));
            } else {
                lValueOf3 = null;
            }
            XReadableMap params = jsEvent.getParams();
            if (params == null || (strOptString = XCollectionsKt.optString(params, PushMessageHelper.ERROR_TYPE, "")) == null || strOptString.length() <= 0) {
                strOptString = null;
            }
            C1077750e2k.LIZ(new C1077760e2l(iUV, j, groupId, Long.valueOf(j3), Long.valueOf(j2), lValueOf2, lValueOf3, lValueOf, strOptString, 1));
            AbsCommentHunterPageItemFragment absCommentHunterPageItemFragment2 = this.c;
            absCommentHunterPageItemFragment2.q = 0L;
            absCommentHunterPageItemFragment2.r = 0L;
            absCommentHunterPageItemFragment2.s = 0L;
        }
    };

    public long BV() {
        return 0L;
    }

    public Observable<String> CV() {
        return null;
    }

    public Map<String, String> EV() {
        return null;
    }

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/page/AbsCommentHunterPageItemFragment";
    }

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbsCommentHunterPageItemFragment";
    }

    public abstract String getTabName();

    public Map<String, Object> xV() {
        return null;
    }

    public String zV() {
        return null;
    }

    @Override // X.AbstractC1060640db9
    public final void onTabUnSelected() {
        FV("switchExitTab", "commentPanelStatus", "method");
    }

    @Override // X.InterfaceC1057810dWa
    public final RecyclerView provideScrollView() {
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        return AV((ViewGroup) view);
    }

    @Override // X.InterfaceC1057810dWa
    public final String getTabDisplayTitle() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTabName());
        sb.append(' ');
        String displayCount = CommentDisplayHelper.getDisplayCount(Long.valueOf(this.l));
        if (StringsKt__StringsKt.contains$default((CharSequence) displayCount, (CharSequence) "w", false, 2, (Object) null)) {
            displayCount = StringsKt__StringsJVMKt.replace$default(displayCount, "w", "万", false, 4, (Object) null);
        }
        sb.append((Object) displayCount);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1077730e2i lynxTabJsEventSubscriber = this.u;
        Intrinsics.checkNotNullParameter(lynxTabJsEventSubscriber, "lynxTabJsEventSubscriber");
        HunterContainerView hunterContainerView = this.h;
        if (hunterContainerView != null) {
            hunterContainerView.unregisterListener(lynxTabJsEventSubscriber.a, lynxTabJsEventSubscriber);
        }
        C1077740e2j lynxTabJsEventSubscriber2 = this.v;
        Intrinsics.checkNotNullParameter(lynxTabJsEventSubscriber2, "lynxTabJsEventSubscriber");
        HunterContainerView hunterContainerView2 = this.h;
        if (hunterContainerView2 != null) {
            hunterContainerView2.unregisterListener(lynxTabJsEventSubscriber2.a, lynxTabJsEventSubscriber2);
        }
        Disposable disposable = this.f11514m;
        if (disposable != null) {
            disposable.dispose();
        }
        HunterContainerView hunterContainerView3 = this.h;
        if (hunterContainerView3 != null) {
            hunterContainerView3.destroy();
        }
    }

    @Override // X.AbstractC1060640db9
    public final void refresh() throws JSONException {
        String aid;
        ViewGroup viewGroup;
        String aid2;
        boolean z;
        Disposable disposable;
        String str = this.o;
        Aweme aweme = this.c;
        Disposable disposableSubscribe = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid) || (viewGroup = this.j) == null) {
            return;
        }
        if (this.q == 0) {
            this.q = System.currentTimeMillis();
            this.r = 0L;
            this.s = 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1077730e2i lynxTabJsEventSubscriber = this.u;
        Intrinsics.checkNotNullParameter(lynxTabJsEventSubscriber, "lynxTabJsEventSubscriber");
        HunterContainerView hunterContainerView = this.h;
        if (hunterContainerView != null) {
            hunterContainerView.unregisterListener(lynxTabJsEventSubscriber.a, lynxTabJsEventSubscriber);
        }
        C1077740e2j lynxTabJsEventSubscriber2 = this.v;
        Intrinsics.checkNotNullParameter(lynxTabJsEventSubscriber2, "lynxTabJsEventSubscriber");
        HunterContainerView hunterContainerView2 = this.h;
        if (hunterContainerView2 != null) {
            hunterContainerView2.unregisterListener(lynxTabJsEventSubscriber2.a, lynxTabJsEventSubscriber2);
        }
        HunterContainerView hunterContainerView3 = this.h;
        if (hunterContainerView3 != null) {
            hunterContainerView3.destroy();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        this.n = null;
        this.p = false;
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d04be, viewGroup);
        this.h = (HunterContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.kwf);
        C1077730e2i lynxTabJsEventSubscriber3 = this.u;
        Intrinsics.checkNotNullParameter(lynxTabJsEventSubscriber3, "lynxTabJsEventSubscriber");
        HunterContainerView hunterContainerView4 = this.h;
        if (hunterContainerView4 != null) {
            hunterContainerView4.registerListener(lynxTabJsEventSubscriber3.a, lynxTabJsEventSubscriber3);
        }
        C1077740e2j lynxTabJsEventSubscriber4 = this.v;
        Intrinsics.checkNotNullParameter(lynxTabJsEventSubscriber4, "lynxTabJsEventSubscriber");
        HunterContainerView hunterContainerView5 = this.h;
        if (hunterContainerView5 != null) {
            hunterContainerView5.registerListener(lynxTabJsEventSubscriber4.a, lynxTabJsEventSubscriber4);
        }
        this.s = System.currentTimeMillis() - jCurrentTimeMillis;
        Aweme aweme2 = this.c;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        this.o = aid2;
        Observable<String> observableCV = CV();
        if (observableCV != null) {
            z = true;
        } else {
            z = false;
        }
        GV(z);
        Disposable disposable2 = this.f11514m;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.f11514m) != null) {
            disposable.dispose();
        }
        if (observableCV != null) {
            disposableSubscribe = observableCV.subscribe(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 573), 53), new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 574), 53));
        }
        this.f11514m = disposableSubscribe;
        HunterContainerView hunterContainerView6 = this.h;
        if (hunterContainerView6 != null) {
            hunterContainerView6.getLynxView();
        }
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onCommentPageScreenStateChange(boolean z) {
        String str;
        if (z) {
            str = "enterFullscreen";
        } else {
            str = "exitFullscreen";
        }
        FV(str, "commentPanelStatus", "method");
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public void onCommentRootChange(CommentRoot<?> commentRoot) {
        super.onCommentRootChange(commentRoot);
        this.l = BV();
    }

    public final RecyclerView AV(ViewGroup viewGroup) {
        RecyclerView recyclerViewAV;
        if (viewGroup instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) viewGroup;
            if (recyclerView.isAttachedToWindow()) {
                return recyclerView;
            }
        }
        int childCount = viewGroup.getChildCount();
        if (childCount <= 0) {
            return null;
        }
        int i = 0;
        do {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RecyclerView) {
                RecyclerView recyclerView2 = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                if (recyclerView2.isAttachedToWindow()) {
                    return recyclerView2;
                }
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) && (recyclerViewAV = AV((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null) {
                return recyclerViewAV;
            }
            i++;
        } while (i < childCount);
        return null;
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public void onTabSelected(String str) {
        String aid;
        String str2 = this.o;
        Aweme aweme = this.c;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(str2, aid)) {
            this.q = System.currentTimeMillis();
        }
        FV("switchEnterTab", "commentPanelStatus", "method");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void GV(boolean r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment.GV(boolean):void");
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public void onCommentPageDismiss(Activity activity, String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        FV("hide", "commentPanelStatus", "method");
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public void onCommentPageShow(Activity activity, Integer num) {
        FV("show", "commentPanelStatus", "method");
    }

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.edk);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d04bf, null, false);
    }

    public final void FV(Object value, String str, String key) {
        Unit unit;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(key, value));
        if (mapMutableMapOf != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : mapMutableMapOf.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                HunterContainerView hunterContainerView = this.h;
                if (hunterContainerView != null) {
                    hunterContainerView.LJIIZILJ(str, jSONObject);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pag.AbsCommentHunterPageItemFragment", "sendEventToFe", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
