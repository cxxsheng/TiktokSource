package com.ss.android.ugc.aweme.feed.widget.livetabrecom;

import X.AbstractC925730a5Y;
import X.C05ME;
import X.C1621630sBy;
import X.C23611096w;
import X.C280530AsK;
import X.C775700UOf;
import X.C916570Zqm;
import X.C916640Zqt;
import X.C916660Zqv;
import X.C916790Zr8;
import X.C920700ZxR;
import X.C920890Zxk;
import X.C921650Zyy;
import X.C922050Zzc;
import X.C924990a4M;
import X.C925070a4U;
import X.C925080a4V;
import X.C925390a50;
import X.InterfaceC916960ZrP;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.model.LivePreviewExitGuideConfig;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewExitGuideData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExitGuideData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.PreviewDialogPriority;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewExitGuideType;
import com.ss.android.ugc.aweme.homepage.land.IHomePageTabsChangeService;
import com.ss.android.ugc.aweme.homepage.landing.listen.HomePageTabsOnSelectDelegte;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes16.dex */
public final class PreviewTabLiveGuideWidget extends AbstractC925730a5Y implements InterfaceC916960ZrP {
    public PreviewExitGuideData o;
    public C05ME p;
    public Room q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public IHomePageTabsChangeService f10190t;
    public final Lazy u = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(885));
    public TextView v;
    public String w;
    public boolean x;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "PreviewTabLiveGuideWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.ui_;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        this.r = true;
    }

    @Override // X.InterfaceC916960ZrP
    public final C916570Zqm Y4() {
        PreviewDialogPriority previewDialogPriority = PreviewDialogPriority.LIVE_TAB_EXIT_GUIDE;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C916660Zqv.class, C916640Zqt.class});
        C916790Zr8 c916790Zr8 = C925080a4V.LIZ;
        return new C916570Zqm(previewDialogPriority, listListOf, C925080a4V.LIZIZ, C925080a4V.LIZ);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        if (ViewLeakFixV3.LIZ()) {
            IHomePageTabsChangeService iHomePageTabsChangeService = this.f10190t;
            if (iHomePageTabsChangeService != null) {
                iHomePageTabsChangeService.removeAllHomePageTabsChangeListener();
            }
            this.f10190t = null;
        }
    }

    @Override // X.InterfaceC916960ZrP
    public final void c0() {
        String str;
        C922050Zzc unRecyclableData = getUnRecyclableData();
        if (unRecyclableData != null) {
            unRecyclableData.LJ = false;
        }
        C922050Zzc unRecyclableData2 = getUnRecyclableData();
        Long lValueOf = null;
        if ((unRecyclableData2 instanceof C920700ZxR) && unRecyclableData2 != null) {
            unRecyclableData2.LJIIZILJ = true;
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        if (!this.x) {
            str = null;
        } else {
            str = this.w;
        }
        this.w = str;
        Room room = this.q;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        }
        C924990a4M.LIZ(lValueOf);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        Long lValueOf;
        super.hi();
        this.r = false;
        this.s = false;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup == null || viewGroup.getVisibility() != 8) {
            C925390a50.LIZ(this);
        }
        EventBusWrapper.unregister(this);
        Room room = this.q;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        C924990a4M.LIZ(lValueOf);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        this.r = false;
        this.s = false;
        Long lValueOf = null;
        this.o = null;
        ViewGroup viewGroup = this.containerView;
        if ((viewGroup instanceof ViewGroup) && viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        EventBusWrapper.unregister(this);
        IHomePageTabsChangeService iHomePageTabsChangeService = this.f10190t;
        if (iHomePageTabsChangeService != null) {
            iHomePageTabsChangeService.removeAllHomePageTabsChangeListener();
        }
        this.f10190t = null;
        Room room = this.q;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        }
        C924990a4M.LIZ(lValueOf);
    }

    public final String wi() {
        List<User> userList;
        PreviewExitGuideData previewExitGuideData = this.o;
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

    @Override // X.InterfaceC916960ZrP
    public final void P2() {
        String string;
        TextView scrollTextView;
        String str;
        String str2;
        Context context;
        PreviewExitGuideData previewExitGuideData = this.o;
        if (previewExitGuideData != null) {
            C922050Zzc unRecyclableData = getUnRecyclableData();
            Long lValueOf = null;
            if (!(unRecyclableData instanceof C920700ZxR)) {
                unRecyclableData = null;
            }
            if (unRecyclableData != null) {
                unRecyclableData.LJIIZILJ = true;
            }
            if (this.p == null && (context = this.context) != null) {
                this.p = new C05ME(context);
            }
            String schema = previewExitGuideData.getSchema();
            if (schema != null) {
                string = Uri.parse(schema).buildUpon().appendQueryParameter("enter_method", "feed_preview").build().toString();
            } else {
                string = null;
            }
            previewExitGuideData.setSchema(string);
            C05ME c05me = this.p;
            if (c05me != null) {
                C05ME.LIZ(c05me, previewExitGuideData, new PreviewTabLiveGuideWidget$showDialogAction$1$2(this), new PreviewTabLiveGuideWidget$showDialogAction$1$3(this));
            }
            C05ME c05me2 = this.p;
            if (c05me2 != null) {
                scrollTextView = c05me2.getScrollTextView();
            } else {
                scrollTextView = null;
            }
            this.v = scrollTextView;
            ViewGroup viewGroup = this.containerView;
            if ((viewGroup instanceof ViewGroup) && viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
            ViewGroup viewGroup2 = this.containerView;
            if ((viewGroup2 instanceof ViewGroup) && viewGroup2 != null) {
                viewGroup2.addView(this.p);
            }
            ViewGroup viewGroup3 = this.containerView;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            C922050Zzc unRecyclableData2 = getUnRecyclableData();
            if (unRecyclableData2 != null) {
                unRecyclableData2.LJ = true;
            }
            Lazy lazy = LiveExitGuidePreviewShowKeva.LIZ;
            Room room = this.q;
            if (room != null) {
                lValueOf = Long.valueOf(room.getId());
            }
            String roomId = String.valueOf(lValueOf);
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            C925070a4U.LIZIZ.LIZJ(new C23611096w(roomId));
            Room room2 = this.q;
            if (room2 != null) {
                LiveLogParam liveLogParamFromRoom = LiveLogParamUtilKt.fromRoom(LiveLogParam.LJIIIZ, room2);
                VHPreviewContext vHPreviewContextEh = Eh();
                String str3 = "";
                if (vHPreviewContextEh == null || (str = vHPreviewContextEh.j) == null) {
                    str = "";
                }
                liveLogParamFromRoom.LIZ = str;
                liveLogParamFromRoom.LIZIZ = "live_cell";
                liveLogParamFromRoom.LJ = "click";
                VHPreviewContext vHPreviewContextEh2 = Eh();
                if (vHPreviewContextEh2 != null && (str2 = vHPreviewContextEh2.o) != null) {
                    str3 = str2;
                }
                liveLogParamFromRoom.LIZJ("request_id", str3);
                ui(liveLogParamFromRoom);
                this.w = UUID.randomUUID().toString();
                LiveOuterService.LLLLLLIL().LLIIIJ();
                C921650Zyy.LIZ.LIZIZ("livesdk_leavescene_tablive_guide_show", liveLogParamFromRoom);
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        super.Wh();
        Disposable disposableSubscribe = Eh().Zk1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 548), 206));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
        Disposable disposableSubscribe2 = Eh().cl1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 549), 206));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        autoDispose(disposableSubscribe2);
        IHomePageTabsChangeService iHomePageTabsChangeServiceLIZ = HomePageTabsOnSelectDelegte.LIZ();
        this.f10190t = iHomePageTabsChangeServiceLIZ;
        iHomePageTabsChangeServiceLIZ.registerHomePageTabsChangeListener(new ALambdaS906S0100000_22(this, 550));
        Disposable disposableSubscribe3 = Eh().hl1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 551), 206));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        autoDispose(disposableSubscribe3);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        this.q = room;
    }

    public final void onCountDownEvent(int i) {
        String strLIZ;
        TextView textView = this.v;
        if (textView != null) {
            if (i == 0) {
                strLIZ = C1621630sBy.LJJIII(R.string.__res_0x7f1152f3);
            } else {
                strLIZ = C920890Zxk.LIZ(i);
            }
            textView.setText(strLIZ);
        }
    }

    @Subscribe
    public final void onReceiveOccupyEvent(C775700UOf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            this.s = true;
            vi(new ALambdaS906S0100000_22(this, 552));
        } else {
            this.s = false;
            C925390a50.LIZIZ(this, false);
        }
    }

    public final void ui(LiveLogParam liveLogParam) {
        String str = this.w;
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            liveLogParam.LIZJ("tablive_guide_id", str);
        }
        String strWi = wi();
        if ((!StringsKt__StringsKt.isBlank(strWi)) && strWi != null) {
            liveLogParam.LIZJ("tablive_guide_anchor_id", strWi);
        }
    }

    public final void vi(Function1<? super Boolean, Unit> function1) {
        C922050Zzc unRecyclableData;
        Long lValueOf;
        int iLIZ;
        if (this.r && (unRecyclableData = getUnRecyclableData()) != null && !unRecyclableData.LJ) {
            Lazy lazy = LiveExitGuidePreviewShowKeva.LIZ;
            Room room = this.q;
            if (room != null) {
                lValueOf = Long.valueOf(room.getId());
            } else {
                lValueOf = null;
            }
            String strValueOf = String.valueOf(lValueOf);
            LivePreviewExitGuideConfig livePreviewExitGuideConfig = (LivePreviewExitGuideConfig) this.u.getValue();
            if (livePreviewExitGuideConfig != null) {
                iLIZ = livePreviewExitGuideConfig.LIZ();
            } else {
                iLIZ = 7;
            }
            LiveExitGuidePreviewShowKeva.LIZIZ(iLIZ, strValueOf, function1);
            return;
        }
        function1.invoke(Boolean.FALSE);
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        String str;
        PreviewExposeData previewExposeData;
        PreviewExposeData previewExposeData2;
        List<IPreviewExitGuideData> previewExitGuideDataList;
        Object next;
        LivePreviewExitGuideConfig livePreviewExitGuideConfig = (LivePreviewExitGuideConfig) this.u.getValue();
        if (livePreviewExitGuideConfig != null && livePreviewExitGuideConfig.LIZIZ()) {
            return false;
        }
        PreviewExitGuideData previewExitGuideData = null;
        if (room != null && (previewExposeData = room.exposeData) != null) {
            FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(previewExposeData);
            if ((flexOriginInstance instanceof PreviewExposeData) && (previewExposeData2 = (PreviewExposeData) flexOriginInstance) != null && (previewExitGuideDataList = previewExposeData2.getPreviewExitGuideDataList()) != null) {
                Iterator<T> it = previewExitGuideDataList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        Integer type = ((IPreviewExitGuideData) next).getType();
                        int type2 = PreviewExitGuideType.LIVE_TAB_GUIDE.getType();
                        if (type != null && type.intValue() == type2) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                FlexModel flexModel = (FlexModel) next;
                if (flexModel != null) {
                    FlexModel flexOriginInstance2 = ModelXCastToKt.getFlexOriginInstance(flexModel);
                    if (flexOriginInstance2 instanceof PreviewExitGuideData) {
                        previewExitGuideData = (PreviewExitGuideData) flexOriginInstance2;
                    }
                }
            }
        }
        this.o = previewExitGuideData;
        if (previewExitGuideData != null) {
            Lazy lazy = LiveExitGuidePreviewShowKeva.LIZ;
            if (vHPreviewContext == null || (str = vHPreviewContext.j) == null) {
                str = "";
            }
            if (LiveExitGuidePreviewShowKeva.LIZ(str)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
