package com.bytedance.android.livesdk.widget;

import X.C04YG;
import X.C1694706da;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1694806db;
import Y.ATListenerS614S0100000_3;
import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.GestureDetectorCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.media.impl.ParentTouchScrollView;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.widget.VSLiveDetailWidget;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class VSLiveDetailWidget extends LiveWidget implements InterfaceC1694806db {
    public final GestureDetectorCompat a;
    public ViewGroup b;
    public ViewGroup c;
    public ViewGroup d;
    public ParentTouchScrollView e;
    public TextView f;
    public TextView g;
    public View h;
    public View i;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1694806db
    public final ViewGroup LLLZLZ() {
        return this.d;
    }

    @Override // X.InterfaceC1694806db
    public final ViewGroup LLZZJLIL() {
        return this.b;
    }

    @Override // X.InterfaceC1694806db
    public final TextView f7() {
        return this.f;
    }

    @Override // X.InterfaceC1694806db
    public final ViewGroup v() {
        return this.c;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (PadConfigUtils.LIZJ()) {
            return R.layout.__res_0x7f0d435e;
        }
        return R.layout.__res_0x7f0d435d;
    }

    @Override // X.InterfaceC1694806db
    public final boolean isShowing() {
        View view = this.contentView;
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1694806db
    public final void s() {
        View view = this.contentView;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public VSLiveDetailWidget() {
        Context context = this.context;
        final AFLambdaS299S0000000_3 aFLambdaS299S0000000_3 = AFLambdaS299S0000000_3.get$arr$(392);
        this.a = new GestureDetectorCompat(context, new GestureDetector.SimpleOnGestureListener(aFLambdaS299S0000000_3) { // from class: X.067S
            public final Function0<Unit> a;

            {
                this.a = aFLambdaS299S0000000_3;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function0<Unit> function0 = this.a;
                if (function0 != null) {
                    function0.invoke();
                    return true;
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                Function0<Unit> function0 = this.a;
                if (function0 != null) {
                    function0.invoke();
                    return true;
                }
                return true;
            }
        });
    }

    @Override // X.InterfaceC1694806db
    public final void LLJJJJ() {
        this.contentView.setVisibility(0);
        ParentTouchScrollView parentTouchScrollView = this.e;
        if (parentTouchScrollView != null) {
            parentTouchScrollView.scrollTo(0, 0);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_intro_title_click", Room.class, C274780Aj3.class);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_intro_panel_show", Room.class, C274780Aj3.class);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1694706da.LIZ = null;
        C1694706da.LIZIZ.clear();
        C1694706da.LIZJ = null;
        C1694706da.LIZLLL = null;
        C1694706da.LJ = null;
        C1694706da.LJFF = null;
        C1694706da.LJI = null;
        C1694706da.LJII = null;
        C1694706da.LJIIIIZZ = null;
        C1694706da.LJIIIZ = null;
        C1694706da.LJIIJ = null;
        C1694706da.LJIIJJI = null;
        C1694706da.LJIIL = null;
        C1694706da.LJIILIIL = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        String str;
        super.onCreate();
        C1694706da.LIZ = this;
        int i = 8;
        this.contentView.setVisibility(8);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.contentView, new ATListenerS614S0100000_3(this, 16));
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._0sd_res_0x7f0aae5c);
        this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.vx1);
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._31u_res_0x7f0ac2bf);
        ParentTouchScrollView parentTouchScrollView = (ParentTouchScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._452_res_0x7f0ac9b7);
        this.e = parentTouchScrollView;
        if (parentTouchScrollView != null) {
            parentTouchScrollView.setTopFading(0.5f);
        }
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.pfu);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._454_res_0x7f0ac9b9);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._453_res_0x7f0ac9b8);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._45k_res_0x7f0ac9a3);
        String strReplace$default = null;
        Room room = (Room) this.dataCenter.get("data_room", (String) null);
        if (room != null && (str = room.introduction) != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "\n", "\n\n", false, 4, (Object) null);
        }
        TextView textView = this.g;
        if (textView != null) {
            textView.setText(strReplace$default);
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            TimonTransmit.android_view_View_post(textView2, new Runnable() { // from class: X.068m
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    VSLiveDetailWidget vSLiveDetailWidget = this.a;
                    ParentTouchScrollView parentTouchScrollView2 = vSLiveDetailWidget.e;
                    if (parentTouchScrollView2 != null) {
                        parentTouchScrollView2.setGetContentBottom(new ALambdaS834S0100000_3(vSLiveDetailWidget, 454));
                    }
                }
            });
        }
        View view = this.i;
        if (view != null) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
            if (roomContextLIZLLL != null && roomContextLIZLLL.x0()) {
                i = 0;
            }
            view.setVisibility(i);
        }
    }
}
