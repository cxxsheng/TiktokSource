package com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler;

import X.AbstractC916820ZrB;
import X.AbstractC916920ZrL;
import X.C0ZVG;
import X.C157200cB;
import X.C1986207jV;
import X.C916910ZrK;
import X.C919260Zv7;
import X.C922050Zzc;
import X.C924520a3b;
import X.InterfaceC1616790s4A;
import X.InterfaceC920470Zx4;
import X.InterfaceC920560ZxD;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewGuide;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.feed.autoenter.AutoEnterFrequencyControlManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.enterguidearea.LivePreviewAutoEnterTriggerV2;
import com.ss.android.ugc.aweme.feed.widget.entertip.AutoEnterFreqControlUtils;
import com.ss.android.ugc.aweme.feed.widget.entertip.LiveAutoEnterUtils;
import com.ss.android.ugc.aweme.feed.widget.entertip.view.LiveGuideAutoEnterCancelView;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes16.dex */
public final class LiveAutoEnterGuideHandler extends AbsLiveGuideHandler {
    public final C916910ZrK LJIJ;
    public final Function1<Class<? extends AbstractC916820ZrB>, Integer> LJIJI;
    public final CompositeDisposable LJIJJ;
    public LiveGuideAutoEnterCancelView LJIJJLI;
    public LivePreviewAutoEnterTriggerV2 LJIL;

    @Override // X.InterfaceC917520ZsJ
    public final String tag() {
        return "LiveAutoEnterGuideHandler";
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.AbsLiveGuideHandler, X.InterfaceC917520ZsJ
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        C916910ZrK c916910ZrK = this.LJIJ;
        if (c916910ZrK != null) {
            c916910ZrK.f = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.AbsLiveGuideHandler, X.InterfaceC917520ZsJ
    public final void onHolderResume() {
        super.onHolderResume();
        C916910ZrK c916910ZrK = this.LJIJ;
        if (c916910ZrK != null) {
            c916910ZrK.f = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.AbsLiveGuideHandler, X.InterfaceC917520ZsJ
    public final void onLoad() {
        super.onLoad();
        LivePreviewAutoEnterTriggerV2 livePreviewAutoEnterTriggerV2 = new LivePreviewAutoEnterTriggerV2(this.LIZ, this.LJIJ, this.LJIJI);
        this.LJIL = livePreviewAutoEnterTriggerV2;
        livePreviewAutoEnterTriggerV2.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.AbsLiveGuideHandler, X.InterfaceC917520ZsJ
    public final void unbind() {
        super.unbind();
        LivePreviewAutoEnterTriggerV2 livePreviewAutoEnterTriggerV2 = this.LJIL;
        if (livePreviewAutoEnterTriggerV2 != null) {
            livePreviewAutoEnterTriggerV2.LIZ("unbind");
            livePreviewAutoEnterTriggerV2.LJI(false);
            livePreviewAutoEnterTriggerV2.LIZLLL = null;
            livePreviewAutoEnterTriggerV2.LJ = null;
            EventBusWrapper.unregister(livePreviewAutoEnterTriggerV2);
        }
        ViewGroup viewGroup = this.LJIIJ;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.AbsLiveGuideHandler, X.InterfaceC917520ZsJ
    public final void unload() {
        LivePreviewAutoEnterTriggerV2 livePreviewAutoEnterTriggerV2 = this.LJIL;
        if (livePreviewAutoEnterTriggerV2 != null) {
            livePreviewAutoEnterTriggerV2.LJ();
            EventBusWrapper.unregister(livePreviewAutoEnterTriggerV2);
            livePreviewAutoEnterTriggerV2.LJFF.dispose();
        }
        this.LJIJJ.clear();
        LiveGuideAutoEnterCancelView liveGuideAutoEnterCancelView = this.LJIJJLI;
        if (liveGuideAutoEnterCancelView != null) {
            liveGuideAutoEnterCancelView.LIZ(0L);
        }
    }

    @Override // X.InterfaceC917520ZsJ
    public final boolean LJII(Aweme aweme) {
        Room roomLIZ;
        List<String> list = LiveAutoEnterUtils.LIZ;
        VHPreviewContext previewContext = this.LIZ;
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null && roomLIZ.enableAutoEnter) {
            if (LiveAutoEnterUtils.LIZ.contains(previewContext.j)) {
                if (LiveAutoEnterUtils.LIZLLL(previewContext, aweme)) {
                    List<String> list2 = AutoEnterFrequencyControlManager.LIZ;
                    if (AutoEnterFrequencyControlManager.LIZ(new C919260Zv7(roomLIZ.getRoomId(), previewContext.j))) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            if (LiveAutoEnterUtils.LIZLLL(previewContext, aweme) && AutoEnterFreqControlUtils.LIZ(previewContext, aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.AbsLiveGuideHandler, X.InterfaceC917520ZsJ
    public final void LJI(Aweme data, C922050Zzc c922050Zzc) throws JSONException {
        LiveGuideAutoEnterCancelView liveGuideAutoEnterCancelView;
        String enterTip;
        C924520a3b c924520a3b;
        IPreviewExposeData exposeData;
        IPreviewGuide previewGuide;
        IRoom liveRoom;
        IPreviewExposeData exposeData2;
        IPreviewGuide previewGuide2;
        IImageModel icon;
        List<String> urls;
        String str;
        C924520a3b c924520a3b2;
        C924520a3b c924520a3b3;
        IPreviewExposeData exposeData3;
        IPreviewGuide previewGuide3;
        InterfaceC920470Zx4 interfaceC920470Zx4;
        Context context;
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJI(data, c922050Zzc);
        Fragment fragment = this.LIZ.z;
        List<String> enterRollTips = null;
        if (fragment != null && (context = fragment.getContext()) != null) {
            liveGuideAutoEnterCancelView = new LiveGuideAutoEnterCancelView(context, null, 6);
        } else {
            liveGuideAutoEnterCancelView = null;
        }
        this.LJIJJLI = liveGuideAutoEnterCancelView;
        if ((liveGuideAutoEnterCancelView instanceof LiveGuideAutoEnterCancelView) && liveGuideAutoEnterCancelView != null) {
            List<String> list = LiveAutoEnterUtils.LIZ;
            liveGuideAutoEnterCancelView.setStyle(LiveAutoEnterUtils.LIZ(this.LIZ, data).LJ());
        }
        ViewGroup viewGroup = this.LJIIJ;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        ViewGroup viewGroup2 = this.LJIIJ;
        if (viewGroup2 != null) {
            LiveGuideAutoEnterCancelView liveGuideAutoEnterCancelView2 = this.LJIJJLI;
            if (liveGuideAutoEnterCancelView2 != null) {
                liveGuideAutoEnterCancelView2.getView();
            } else {
                liveGuideAutoEnterCancelView2 = null;
            }
            viewGroup2.addView(liveGuideAutoEnterCancelView2);
        }
        LivePreviewAutoEnterTriggerV2 livePreviewAutoEnterTriggerV2 = this.LJIL;
        if (livePreviewAutoEnterTriggerV2 != null) {
            InterfaceC920560ZxD interfaceC920560ZxD = this.LJFF;
            if (interfaceC920560ZxD instanceof InterfaceC920470Zx4) {
                interfaceC920470Zx4 = (InterfaceC920470Zx4) interfaceC920560ZxD;
            } else {
                interfaceC920470Zx4 = null;
            }
            livePreviewAutoEnterTriggerV2.LIZJ(data, interfaceC920470Zx4, this.LJIJJLI);
        }
        IRoom liveRoom2 = data.getLiveRoom();
        if (liveRoom2 != null && (exposeData3 = liveRoom2.getExposeData()) != null && (previewGuide3 = exposeData3.getPreviewGuide()) != null) {
            enterRollTips = previewGuide3.getEnterRollTips();
        }
        boolean zLJIIJ = LJIIJ();
        if (C1986207jV.LIZ(enterRollTips)) {
            InterfaceC920560ZxD interfaceC920560ZxD2 = this.LJFF;
            if ((interfaceC920560ZxD2 instanceof C924520a3b) && (c924520a3b3 = (C924520a3b) interfaceC920560ZxD2) != null) {
                c924520a3b3.setPrepareAutoRollingTips(enterRollTips);
            }
        } else {
            String str2 = "自动进入直播间";
            if (!zLJIIJ) {
                enterTip = "自动进入直播间";
            } else {
                IRoom liveRoom3 = data.getLiveRoom();
                if (liveRoom3 == null || (exposeData = liveRoom3.getExposeData()) == null || (previewGuide = exposeData.getPreviewGuide()) == null || (enterTip = previewGuide.getEnterTip()) == null) {
                    enterTip = "";
                }
            }
            if (enterTip.length() != 0) {
                str2 = enterTip;
            }
            InterfaceC920560ZxD interfaceC920560ZxD3 = this.LJFF;
            if ((interfaceC920560ZxD3 instanceof C924520a3b) && (c924520a3b = (C924520a3b) interfaceC920560ZxD3) != null) {
                c924520a3b.setPrepareAutoTip(str2);
            }
        }
        if (C157200cB.LIZ && zLJIIJ && (liveRoom = data.getLiveRoom()) != null && (exposeData2 = liveRoom.getExposeData()) != null && (previewGuide2 = exposeData2.getPreviewGuide()) != null && (icon = previewGuide2.getIcon()) != null && (urls = icon.getUrls()) != null && urls.size() > 0 && (str = urls.get(0)) != null && str.length() > 0) {
            InterfaceC920560ZxD interfaceC920560ZxD4 = this.LJFF;
            if ((interfaceC920560ZxD4 instanceof C924520a3b) && (c924520a3b2 = (C924520a3b) interfaceC920560ZxD4) != null) {
                c924520a3b2.setPrepareAutoIcon(str);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.AbsLiveGuideHandler
    public final InterfaceC920560ZxD LJIIL(Aweme data, Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (context == null) {
            return null;
        }
        List<String> list = LiveAutoEnterUtils.LIZ;
        return new C924520a3b(context, viewGroup, LiveAutoEnterUtils.LIZ(this.LIZ, data), this.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LiveAutoEnterGuideHandler(VHPreviewContext previewContext, C0ZVG c0zvg, View view, C916910ZrK c916910ZrK, Function1<? super Class<? extends AbstractC916820ZrB>, Integer> getWidgetVisiable) {
        InterfaceC1616790s4A<AbstractC916920ZrL> interfaceC1616790s4AZk1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        super(previewContext, c0zvg, view);
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        Intrinsics.checkNotNullParameter(getWidgetVisiable, "getWidgetVisiable");
        this.LJIJ = c916910ZrK;
        this.LJIJI = getWidgetVisiable;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJIJJ = compositeDisposable;
        if (c916910ZrK != null && (interfaceC1616790s4AZk1 = c916910ZrK.Zk1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AZk1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(previewContext, this, 101), 185))) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }
}
