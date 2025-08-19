package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC916820ZrB;
import X.C0QY6;
import X.C1EWF;
import X.C916540Zqj;
import X.C917070Zra;
import X.C920120ZwV;
import X.InterfaceC916870ZrG;
import X.InterfaceC921980ZzV;
import Y.AConsumerS109S0100000_22;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.keva.Keva;
import com.bytedance.livesdk.preview.base.BottomWidgetPriority;
import com.bytedance.livesdk.preview.enter.EnterRoomManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class PreviewBottomFollowWidget extends AbstractC916820ZrB {
    public static final ArrayList<Long> A = new ArrayList<>();
    public boolean u;
    public boolean v;
    public Disposable y;
    public TextView z;

    /* renamed from: t, reason: collision with root package name */
    public Long f10175t = 0L;
    public final Lazy w = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(621));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(854));

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2235;
    }

    @Override // X.AbstractC916820ZrB, X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.ug5;
    }

    @Override // X.AbstractC916820ZrB
    public final InterfaceC916870ZrG ui() {
        return BottomWidgetPriority.BOTTOM_FOLLOW_WIDGET;
    }

    public final C917070Zra Ii() {
        return (C917070Zra) this.x.getValue();
    }

    public final Keva Ki() {
        return (Keva) this.w.getValue();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        Ci(Eh().G);
    }

    public final void Hi() {
        EnterRoomManager enterRoomManager;
        VHPreviewContext vHPreviewContextEh = Eh();
        if ((vHPreviewContextEh instanceof C920120ZwV) && vHPreviewContextEh != null && (enterRoomManager = vHPreviewContextEh.q) != null) {
            EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
            executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0Zrd
                @Override // X.InterfaceC921980ZzV
                public final void LIZ(Bundle params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                }

                @Override // X.InterfaceC921980ZzV
                public final String tag() {
                    return "bottom_follow";
                }
            });
            executeManager.LIZ(null);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        Disposable disposable = this.y;
        if (disposable != null) {
            disposable.dispose();
        }
        this.u = false;
        if (this.containerView.getVisibility() == 0) {
            zi();
            AbstractC916820ZrB.vi(this, true, 3);
        }
    }

    @Override // X.AbstractC916820ZrB, com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        super.ti();
        this.v = false;
        this.f10175t = 0L;
        Disposable disposable = this.y;
        if (disposable != null) {
            disposable.dispose();
        }
        this.u = false;
    }

    public final void Di() {
        Disposable disposable = this.y;
        if (disposable != null) {
            disposable.dispose();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomid = ");
        sb.append(this.f10175t);
        sb.append("   开始计时隐藏 ");
        sb.append(Ii().LJFF());
        sb.append("s 后隐藏");
        C1EWF.LIZIZ(4, "PreviewFollowWidget_", StringBuilderCache.release(sb));
        this.y = Observable.timer(Ii().LJFF(), TimeUnit.SECONDS).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 447), 167));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        super.Wh();
        this.z = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jbx);
        Eh().q.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0Zrb
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "bottom_follow";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                Intrinsics.checkNotNullParameter(params, "params");
                ViewGroup viewGroup = this.LIZ.containerView;
                if (viewGroup != null && viewGroup.getVisibility() == 0) {
                    List<String> list = C909400ZfD.LIZ;
                    Bundle bundle = new Bundle();
                    bundle.putString("guide_type", "follow_guide");
                    C909400ZfD.LIZ(params, bundle);
                }
            }
        });
        Eh().cl1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 448), 167));
        TextView textView = this.z;
        if (textView != null) {
            textView.setText(Ii().LJ());
        }
    }

    public final void zi() {
        long j = Ki().getLong("PREVIEW_BOTTOM_FOLLOW_NOT_CLICK_KEVA", 0L) + 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomid = ");
        sb.append(this.f10175t);
        sb.append("   记录一次未点击  当前未点击次数 ");
        sb.append(j);
        C1EWF.LIZIZ(4, "PreviewFollowWidget_", StringBuilderCache.release(sb));
        if (j >= Ii().LIZLLL()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("roomid = ");
            sb2.append(this.f10175t);
            sb2.append("   未点击次数达到 ");
            sb2.append(Ii().LIZLLL());
            sb2.append("  ");
            sb2.append(Ii().LIZ());
            sb2.append("天内不再展示");
            C1EWF.LIZIZ(4, "PreviewFollowWidget_", StringBuilderCache.release(sb2));
            Ki().storeLong("PREVIEW_BOTTOM_FOLLOW_NOT_CLICK_KEVA", 0L);
            Ki().storeLong("PREVIEW_BOTTOM_FOLLOW_SHOW_TIMEING_KEVA", System.currentTimeMillis() + (Ii().LIZ() * 86400000));
            return;
        }
        Ki().storeLong("PREVIEW_BOTTOM_FOLLOW_NOT_CLICK_KEVA", j);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        Long lValueOf;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        this.f10175t = lValueOf;
    }

    public final void Li(boolean z) {
        int i;
        C920120ZwV c920120ZwV;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        int i2 = BottomGuideWidget.B;
        C916540Zqj.LIZJ(aweme, Eh(), i, MapsKt__MapsKt.hashMapOf(TuplesKt.to("guide_type", "follow_guide")));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        super.Th(i);
        this.v = true;
        Disposable disposable = this.y;
        if (disposable != null) {
            disposable.dispose();
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("roomid = ");
            sb.append(this.f10175t);
            sb.append("   倒计时清零");
            C1EWF.LIZIZ(4, "PreviewFollowWidget_", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Vh(int i) {
        super.Vh(i);
        if (this.containerView.getVisibility() == 8) {
            if (this.v) {
                Ci(Eh().G);
            }
        } else {
            Li(true);
            Di();
        }
        this.v = false;
    }

    public final void Ci(Room room) {
        if (!Ai(room)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomid = ");
        sb.append(this.f10175t);
        sb.append("   开始计时 ");
        sb.append(Ii().LJI());
        sb.append(" s 后开始展示");
        C1EWF.LIZIZ(4, "PreviewFollowWidget_", StringBuilderCache.release(sb));
        this.y = Observable.timer(Ii().LJI(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, room, 95), 167));
    }

    public final boolean Ai(Room room) {
        Long lValueOf;
        Integer numValueOf;
        User owner;
        FollowInfo followInfo;
        Integer numValueOf2;
        if (!AccountProxyService.userService().isLogin()) {
            return false;
        }
        ArrayList<Long> arrayList = A;
        String str = null;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        if (CollectionsKt___CollectionsKt.contains(arrayList, lValueOf)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("roomid = ");
            sb.append(this.f10175t);
            sb.append("   关注按钮已经展示了");
            C1EWF.LIZIZ(4, "PreviewFollowWidget_", StringBuilderCache.release(sb));
            return false;
        }
        if (room != null) {
            str = room.itemExplicitInfo;
        }
        JSONObject jSONObjectOrNull = AnchorV3ParamKt.toJSONObjectOrNull(str);
        if (jSONObjectOrNull != null && (numValueOf = Integer.valueOf(jSONObjectOrNull.optInt("is_preview_follow"))) != null && numValueOf.intValue() == 1) {
            if (room == null || (owner = room.getOwner()) == null || (followInfo = owner.getFollowInfo()) == null || (numValueOf2 = Integer.valueOf((int) followInfo.followStatus)) == null || (numValueOf2.intValue() != 0 && numValueOf2.intValue() != 3)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("roomid = ");
                sb2.append(this.f10175t);
                sb2.append("   已经关注过了");
                C1EWF.LIZIZ(4, "PreviewFollowWidget_", StringBuilderCache.release(sb2));
                return false;
            }
            long j = Ki().getLong("PREVIEW_BOTTOM_FOLLOW_SHOW_TIMEING_KEVA", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis >= j) {
                return true;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("roomid = ");
            sb3.append(this.f10175t);
            sb3.append("   频控中  还剩下 ");
            sb3.append(C0QY6.LIZ((int) (j - jCurrentTimeMillis)));
            C1EWF.LIZIZ(4, "PreviewFollowWidget_", StringBuilderCache.release(sb3));
            return false;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("roomid = ");
        sb4.append(this.f10175t);
        sb4.append("   服务端下发false");
        C1EWF.LIZIZ(4, "PreviewFollowWidget_", StringBuilderCache.release(sb4));
        return false;
    }

    public final void Gi(Room room) {
        Aweme aweme;
        C920120ZwV c920120ZwV;
        Li(false);
        if (room != null) {
            VHPreviewContext vHPreviewContextEh = Eh();
            String requestId = null;
            if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
                aweme = c920120ZwV.x2;
            } else {
                aweme = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("anchor_id", room.getOwnerUserIdString());
            eventMapBuilderNewBuilder.appendParam("room_id", room.getId());
            eventMapBuilderNewBuilder.appendParam("enter_from", Eh().j);
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", Eh().j);
            eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
            eventMapBuilderNewBuilder.appendParam("request_page", "live");
            eventMapBuilderNewBuilder.appendParam("guide_type", "follow_guide");
            eventMapBuilderNewBuilder.appendParam("follow_target", "audience_to_anchor");
            eventMapBuilderNewBuilder.appendParam("event_page", "live");
            if (aweme != null) {
                requestId = aweme.getRequestId();
            }
            eventMapBuilderNewBuilder.appendParam("request_id", requestId);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_follow", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.PreviewBottomFollowWidget", "com.ss.android.ugc.aweme.feed.widget.PreviewBottomFollowWidget", "mobFollow", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "0");
        }
        Hi();
        this.u = false;
    }

    @Override // X.AbstractC916820ZrB, X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        Aweme aweme;
        boolean z;
        Long lValueOf;
        Boolean boolValueOf;
        List<String> listLIZJ;
        String str;
        IRoom liveRoom;
        IRoom liveRoom2;
        IRoom liveRoom3;
        IRoom liveRoom4;
        C920120ZwV c920120ZwV;
        String str2 = null;
        if ((vHPreviewContext instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContext) != null) {
            aweme = c920120ZwV.x2;
        } else {
            aweme = null;
        }
        if (aweme == null || LiveFeedTypeConfigKt.LIZJ.invoke(aweme).booleanValue() || (((liveRoom = aweme.getLiveRoom()) != null && liveRoom.isPaidRoom()) || (((liveRoom2 = aweme.getLiveRoom()) != null && liveRoom2.isPaidSubscribeRoom()) || LiveFeedTypeConfigKt.LJ.invoke(aweme).booleanValue() || LiveFeedTypeConfigKt.LJFF.invoke(aweme).booleanValue() || (((liveRoom3 = aweme.getLiveRoom()) != null && liveRoom3.isVrRoom()) || ((liveRoom4 = aweme.getLiveRoom()) != null && liveRoom4.isMediaRoom()))))) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomid = ");
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("   canload  ");
        sb.append(z);
        sb.append("  ");
        sb.append(Ii().LIZIZ());
        sb.append("  ");
        List<String> listLIZJ2 = Ii().LIZJ();
        if (listLIZJ2 != null) {
            if (vHPreviewContext != null) {
                str = vHPreviewContext.j;
            } else {
                str = null;
            }
            boolValueOf = Boolean.valueOf(CollectionsKt___CollectionsKt.contains(listLIZJ2, str));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1EWF.LIZIZ(4, "PreviewFollowWidget_", StringBuilderCache.release(sb));
        if (z && Ii().LIZIZ() && (listLIZJ = Ii().LIZJ()) != null) {
            if (vHPreviewContext != null) {
                str2 = vHPreviewContext.j;
            }
            if (CollectionsKt___CollectionsKt.contains(listLIZJ, str2)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
