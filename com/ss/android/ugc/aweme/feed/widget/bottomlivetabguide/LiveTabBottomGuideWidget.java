package com.ss.android.ugc.aweme.feed.widget.bottomlivetabguide;

import X.AbstractC916820ZrB;
import X.C07G0;
import X.C0BE4;
import X.C1067410dm4;
import X.C280530AsK;
import X.C920120ZwV;
import X.C922050Zzc;
import X.C925050a4S;
import X.InterfaceC916870ZrG;
import X.RunnableC925040a4R;
import Y.AConsumerS109S0100000_22;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExitGuideData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.BottomWidgetPriority;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewLiveTabGuideExp;
import com.ss.android.ugc.aweme.feed.experiments.LocalTestGlobalLiveTabFreqSetting;
import com.ss.android.ugc.aweme.feed.widget.livetabrecom.ComplexPreviewTabLiveGuideWidget;
import com.ss.android.ugc.aweme.feed.widget.livetabrecom.LiveExitGuidePreviewShowKeva;
import com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewLiveTabGuideScene;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class LiveTabBottomGuideWidget extends AbstractC916820ZrB {
    public PreviewExitGuideData A;
    public Disposable B;
    public Disposable C;
    public boolean D;
    public String F;
    public Room y;
    public C07G0 z;

    /* renamed from: t, reason: collision with root package name */
    public final String f10178t = "LiveTabBottomGuideWidget";
    public final String u = "tablive_guide_matched";
    public final PreviewLiveTabGuideScene v = PreviewLiveTabGuideScene.BOTTOM_BUTTON_STYLE;
    public final long w = ((C925050a4S) LivePreviewLiveTabGuideExp.LIZIZ.getValue()).LIZ() * 1000;
    public final String x = "tablive_tab_guide_button";
    public final RunnableC925040a4R E = new Runnable() { // from class: X.0a4R
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.Ai();
        }
    };

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LiveTabBottomGuideWidget";
    }

    @Override // X.AbstractC916820ZrB, X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.o_g_res_0x7f0a65fa;
    }

    @Override // X.AbstractC916820ZrB
    public final InterfaceC916870ZrG ui() {
        return BottomWidgetPriority.LIVE_TAB_GUIDE_WIDGET;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ei() {
        super.ei();
        ComplexPreviewTabLiveGuideWidget.F = 0;
        ComplexPreviewTabLiveGuideWidget.G = "";
        this.A = null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        super.Zh();
        Disposable disposable = this.C;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.B;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Ai();
        MainThreadPostUtils.LIZLLL(this.E);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        Disposable disposable = this.C;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.B;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Ai();
        MainThreadPostUtils.LIZLLL(this.E);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        Disposable disposable = this.B;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        this.B = C0BE4.LIZ.LIZIZ(this.u).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 481), 177));
    }

    public final void Ai() {
        int childCount;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            childCount = viewGroup.getChildCount();
        } else {
            childCount = 0;
        }
        if (childCount > 0) {
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
            }
            if (LocalTestGlobalLiveTabFreqSetting.LIZ()) {
                C1067410dm4.LIZIZ.LJII(this.x);
            }
        }
        C922050Zzc unRecyclableData = getUnRecyclableData();
        if (unRecyclableData != null) {
            unRecyclableData.LJ = false;
        }
        AbstractC916820ZrB.vi(this, true, 3);
        if (this.D) {
            this.D = false;
            Gi(false, true);
        } else {
            ComplexPreviewTabLiveGuideWidget.F = 0;
            ComplexPreviewTabLiveGuideWidget.G = "";
            this.A = null;
            Gi(false, false);
        }
    }

    public final String Di() {
        List<User> userList;
        PreviewExitGuideData previewExitGuideData = this.A;
        String strRelease = "";
        if (previewExitGuideData != null && (userList = previewExitGuideData.getUserList()) != null) {
            int i = 0;
            for (Object obj : userList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                User user = (User) obj;
                if (C280530AsK.LIZIZ(user.getIdStr())) {
                    if (i != 0 && strRelease.length() != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        sb.append(',');
                        sb.append(user.getIdStr());
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append(user.getIdStr());
                        strRelease = StringBuilderCache.release(sb2);
                    }
                }
                i = i2;
            }
        }
        return strRelease;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ci() {
        /*
            r10 = this;
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r10.y
            r5 = 0
            if (r0 == 0) goto L83
            com.bytedance.android.live.base.model.user.User r0 = r0.getOwner()
            if (r0 == 0) goto L83
            com.bytedance.android.live.base.model.user.FollowInfo r0 = r0.getFollowInfo()
            if (r0 == 0) goto L83
            long r3 = r0.followStatus
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L20
            r1 = 2
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L83
        L20:
            r8 = 1
        L21:
            io.reactivex.disposables.Disposable r1 = r10.C
            if (r1 == 0) goto L30
            boolean r0 = r1.isDisposed()
            r0 = r0 ^ 1
            if (r0 == 0) goto L30
            r1.dispose()
        L30:
            X.0a4P r0 = com.ss.android.ugc.aweme.feed.widget.livetabrecom.PreviewLiveTabGuideApi.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.feed.widget.livetabrecom.PreviewLiveTabGuideApi r4 = X.C925020a4P.LIZIZ
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r10.y
            if (r0 == 0) goto L3f
            long r5 = r0.getId()
        L3f:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r10.y
            if (r0 == 0) goto L49
            java.lang.String r7 = r0.getOwnerUserIdString()
            if (r7 != 0) goto L4b
        L49:
            java.lang.String r7 = "0"
        L4b:
            com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewLiveTabGuideScene r0 = r10.v
            java.lang.String r9 = r0.getScene()
            io.reactivex.Observable r1 = r4.fetchLiveTabGuide(r5, r7, r8, r9)
            X.0sbg r0 = com.bytedance.android.live.core.utils.rxutils.RxUtil.LIZ
            X.0aal r0 = new X.0aal
            r0.<init>()
            io.reactivex.Observable r4 = r1.compose(r0)
            kotlin.jvm.internal.ALambdaS906S0100000_22 r1 = new kotlin.jvm.internal.ALambdaS906S0100000_22
            r0 = 479(0x1df, float:6.71E-43)
            r1.<init>(r10, r0)
            Y.AConsumerS109S0100000_22 r3 = new Y.AConsumerS109S0100000_22
            r0 = 177(0xb1, float:2.48E-43)
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS906S0100000_22 r2 = new kotlin.jvm.internal.ALambdaS906S0100000_22
            r0 = 480(0x1e0, float:6.73E-43)
            r2.<init>(r10, r0)
            Y.AConsumerS109S0100000_22 r1 = new Y.AConsumerS109S0100000_22
            r0 = 177(0xb1, float:2.48E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r4.subscribe(r3, r1)
            r10.C = r0
            return
        L83:
            r8 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.bottomlivetabguide.LiveTabBottomGuideWidget.Ci():void");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        boolean z = Eh() instanceof C920120ZwV;
        this.y = room;
    }

    public final void zi(LiveLogParam liveLogParam) {
        String str = this.F;
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            liveLogParam.LIZJ("tablive_guide_id", str);
        }
        String strDi = Di();
        if ((!StringsKt__StringsKt.isBlank(strDi)) && strDi != null) {
            liveLogParam.LIZJ("tablive_guide_anchor_id", strDi);
        }
    }

    public final void Gi(boolean z, boolean z2) {
        String string;
        if (z) {
            string = UUID.randomUUID().toString();
        } else if (!z2) {
            string = null;
        } else {
            string = this.F;
        }
        this.F = string;
    }

    @Override // X.AbstractC916820ZrB, X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        String str;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || topTabAbility.getTabPosition("homepage_tablive") < 0 || ((C925050a4S) LivePreviewLiveTabGuideExp.LIZIZ.getValue()).LIZIZ() != 1) {
            return false;
        }
        Lazy lazy = LiveExitGuidePreviewShowKeva.LIZ;
        if (vHPreviewContext == null || (str = vHPreviewContext.j) == null) {
            str = "";
        }
        return LiveExitGuidePreviewShowKeva.LIZ(str);
    }
}
