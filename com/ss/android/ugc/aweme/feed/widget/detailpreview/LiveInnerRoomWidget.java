package com.ss.android.ugc.aweme.feed.widget.detailpreview;

import X.C917680ZsZ;
import X.C927310a86;
import X.C927510a8Q;
import X.InterfaceC927350a8A;
import Y.AConsumerS109S0100000_22;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.setting.LiveSearchSlideJerkOptAB;
import com.ss.android.ugc.aweme.feed.utils.task.LiveExternalTaskScene;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import org.json.JSONException;

/* loaded from: classes16.dex */
public final class LiveInnerRoomWidget extends AbsInnerRoomWidget {
    public Disposable F;
    public boolean G;

    @Override // com.ss.android.ugc.aweme.feed.widget.detailpreview.AbsInnerRoomWidget, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.detailpreview.AbsInnerRoomWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() throws NumberFormatException {
        super.ti();
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.detailpreview.AbsInnerRoomWidget, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.F;
        if (disposable != null) {
            disposable.dispose();
        }
        this.F = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.detailpreview.AbsInnerRoomWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        Activity activity;
        super.Zh();
        Context context = this.context;
        if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null && activity.isFinishing()) {
            stopRoom("StopPreview");
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ei() {
        super.ei();
        this.G = false;
        stopRoom("UnBind");
        Disposable disposable = this.F;
        if (disposable != null) {
            disposable.dispose();
        }
        this.F = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.detailpreview.AbsInnerRoomWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() throws JSONException {
        super.gi();
        this.G = true;
        Pi();
        if (!C917680ZsZ.LIZ()) {
            wi(8, "onViewHolderSelect");
        }
    }

    public final void Pi() {
        Disposable disposable = this.F;
        if (disposable != null) {
            disposable.dispose();
        }
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        Boolean bool = Boolean.TRUE;
        this.F = iLiveOuterServiceLLLLLLIL.LJJLIIIJL(bool, bool).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 493), 181));
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.detailpreview.AbsInnerRoomWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() throws JSONException {
        InterfaceC927350a8A interfaceC927350a8A;
        super.hi();
        this.G = false;
        Disposable disposable = this.F;
        if (disposable != null) {
            disposable.dispose();
        }
        this.F = null;
        if (LiveSearchSlideJerkOptAB.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DetailPreviewLive, InnerRoomWidget : preStopRoom ");
            sb.append(Ki());
            sb.append("   from : ");
            sb.append("UnSelect");
            sb.append("      containerView.visibility = ");
            sb.append(this.containerView.getVisibility());
            Ni(StringBuilderCache.release(sb));
            if (Ki()) {
                C927310a86 c927310a86 = this.D;
                if (c927310a86 != null && (interfaceC927350a8A = c927310a86.LIZIZ) != null) {
                    interfaceC927350a8A.LJJJLIIL();
                }
                this.z = null;
            }
        }
        boolean z = C927510a8Q.LIZ;
        C927510a8Q.LIZ(LiveExternalTaskScene.STOP_LIVE, new Runnable() { // from class: X.0a8K
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.stopRoom("UnSelect");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.detailpreview.AbsInnerRoomWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        super.Qh(room);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        super.Th(i);
        if (this.G) {
            Disposable disposable = this.F;
            if (disposable != null) {
                disposable.dispose();
            }
            this.F = null;
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Vh(int i) throws JSONException {
        super.Vh(i);
        if (LiveOuterService.LLLLLLIL().LIZIZ()) {
            Oi(sx());
        }
        if (this.G) {
            Pi();
        }
    }
}
