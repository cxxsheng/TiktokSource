package com.ss.android.ugc.aweme.feed.widget;

import X.C0ZO6;
import X.C0ZSD;
import X.C0ZUU;
import X.C0ZVG;
import X.C142400Zn;
import X.C1EWF;
import X.C2278908pc;
import X.C904290ZSu;
import X.C908190ZdG;
import X.InterfaceC1616790s4A;
import Y.AConsumerS109S0100000_22;
import android.content.res.Configuration;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.feed.widget.background.BackgroundFrameBlurPreview;
import com.ss.android.ugc.aweme.live.utils.LiveScreenUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public class LivePreviewCoverWidget extends VHWidget {
    public RemoteImageView o;
    public Room p;
    public Aweme q;
    public C908190ZdG r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public BackgroundFrameBlurPreview f10157t;
    public boolean u;
    public boolean v;
    public final CompositeDisposable w = new CompositeDisposable();

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewCoverWidget";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.root_view;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        RemoteImageView remoteImageView = this.o;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
    }

    public int ui() {
        Lazy lazy = LiveScreenUtils.LIZ;
        return LiveScreenUtils.LIZIZ(this.context);
    }

    public int vi() {
        Lazy lazy = LiveScreenUtils.LIZ;
        return LiveScreenUtils.LIZLLL(this.context);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        super.Zh();
        this.v = false;
        BackgroundFrameBlurPreview backgroundFrameBlurPreview = this.f10157t;
        if (backgroundFrameBlurPreview != null) {
            Disposable disposable = backgroundFrameBlurPreview.LJFF;
            if (disposable != null) {
                disposable.dispose();
                backgroundFrameBlurPreview.LIZLLL = true;
                backgroundFrameBlurPreview.LIZJ = false;
                backgroundFrameBlurPreview.LJ = null;
            }
            backgroundFrameBlurPreview.LJFF = null;
            backgroundFrameBlurPreview.LJI = false;
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        this.p = null;
        this.q = null;
        this.s = 0;
        this.w.clear();
        BackgroundFrameBlurPreview backgroundFrameBlurPreview = this.f10157t;
        if (backgroundFrameBlurPreview != null) {
            backgroundFrameBlurPreview.LIZJ = false;
            backgroundFrameBlurPreview.LIZLLL = false;
            backgroundFrameBlurPreview.LJ = null;
            Disposable disposable = backgroundFrameBlurPreview.LJFF;
            if (disposable != null) {
                disposable.dispose();
            }
            backgroundFrameBlurPreview.LJFF = null;
            C0ZVG c0zvg = backgroundFrameBlurPreview.LIZIZ;
            if (c0zvg != null) {
                c0zvg.p = null;
            }
            backgroundFrameBlurPreview.LJI = false;
        }
        this.u = false;
    }

    public final void wi() {
        RemoteImageView remoteImageView;
        ViewGroup.LayoutParams layoutParams;
        ScreenUtils.initScreenSize(this.context);
        int iVi = vi();
        int iUi = ui();
        if (!C0ZUU.LIZ() && (remoteImageView = this.o) != null && (layoutParams = remoteImageView.getLayoutParams()) != null) {
            layoutParams.width = iVi;
            layoutParams.height = iUi;
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        RemoteImageView remoteImageView;
        super.Wh();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.v_w_res_0x7f0a921a);
        } else {
            remoteImageView = null;
        }
        this.o = remoteImageView;
        if (remoteImageView != null) {
            remoteImageView.setAlpha(C142400Zn.LIZ);
        }
        Nh(C904290ZSu.class);
        this.r = (C908190ZdG) Nh(C908190ZdG.class);
        Nh(C0ZSD.class);
        this.f10157t = new BackgroundFrameBlurPreview(this.o, (C0ZVG) Nh(C0ZVG.class));
        C0ZVG c0zvg = (C0ZVG) Nh(C0ZVG.class);
        if (c0zvg != null) {
            c0zvg.v.observe(this, new C2278908pc(new ALambdaS888S0100000_4(this, 233)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        boolean zAreEqual;
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        PublishSubject publishSubjectOnEvent;
        LiveMode streamType;
        ILivePlayerClient iLivePlayerClient;
        ILivePlayerClient iLivePlayerClient2;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        Room room;
        RoomFeedCellStruct roomFeedCellStruct;
        IRoom iRoom;
        super.Yh();
        this.v = true;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            Aweme aweme = this.q;
            if (aweme == null || (roomFeedCellStruct = aweme.getRoomFeedCellStruct()) == null || (iRoom = roomFeedCellStruct.rawRoom) == null || (room = AwemeUtilsKt.toRoom(iRoom)) == null) {
                room = this.p;
            }
            liveService.processPicoRoom(room, this.context);
        }
        C0ZVG c0zvg = (C0ZVG) Nh(C0ZVG.class);
        if (c0zvg != null && (iLivePlayerClient2 = c0zvg.c) != null && (eventHub = iLivePlayerClient2.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null) {
            zAreEqual = Intrinsics.areEqual(firstFrame.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        T tSubscribe = 0;
        Boolean boolValueOf = null;
        tSubscribe = 0;
        tSubscribe = 0;
        if (zAreEqual) {
            BackgroundFrameBlurPreview backgroundFrameBlurPreview = this.f10157t;
            if (backgroundFrameBlurPreview != null) {
                C0ZVG c0zvg2 = (C0ZVG) Nh(C0ZVG.class);
                if (c0zvg2 != null) {
                    iLivePlayerClient = c0zvg2.c;
                } else {
                    iLivePlayerClient = null;
                }
                backgroundFrameBlurPreview.LJ = iLivePlayerClient;
            }
            BackgroundFrameBlurPreview backgroundFrameBlurPreview2 = this.f10157t;
            if (backgroundFrameBlurPreview2 != null) {
                Room room2 = this.p;
                if (room2 != null) {
                    streamType = room2.getStreamType();
                } else {
                    streamType = null;
                }
                Room room3 = this.p;
                if (room3 != null) {
                    boolValueOf = Boolean.valueOf(room3.isMergeVSRoom());
                }
                backgroundFrameBlurPreview2.LIZIZ(streamType, boolValueOf);
                return;
            }
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C0ZVG c0zvg3 = (C0ZVG) Nh(C0ZVG.class);
        if (c0zvg3 != null && (interfaceC1616790s4ABl1 = c0zvg3.bl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ABl1.onEvent()) != null) {
            tSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, (LivePreviewCoverWidget) objectRef, (Ref.ObjectRef<Disposable>) 92), 156));
        }
        objectRef.element = tSubscribe;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Sh(int i) {
        super.Sh(i);
        BackgroundFrameBlurPreview backgroundFrameBlurPreview = this.f10157t;
        if (backgroundFrameBlurPreview != null) {
            Disposable disposable = backgroundFrameBlurPreview.LJFF;
            if (disposable != null) {
                disposable.dispose();
                backgroundFrameBlurPreview.LIZLLL = true;
                backgroundFrameBlurPreview.LIZJ = false;
                backgroundFrameBlurPreview.LJ = null;
            }
            backgroundFrameBlurPreview.LJFF = null;
            backgroundFrameBlurPreview.LJI = false;
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        int i = newConfig.screenWidthDp;
        int i2 = this.s;
        if (i2 != 0 && i2 != i) {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0ZNg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.wi();
                    }
                });
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onConfigurationChanged, screenWidth: ");
            sb.append(this.s);
            sb.append(" to ");
            sb.append(i);
            C1EWF.LIZIZ(4, "LivePreviewCoverWidget", StringBuilderCache.release(sb));
        }
        this.s = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0136  */
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Qh(com.bytedance.android.livesdkapi.depend.model.live.Room r14) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewCoverWidget.Qh(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }
}
