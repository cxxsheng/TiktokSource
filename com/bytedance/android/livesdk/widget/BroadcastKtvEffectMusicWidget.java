package com.bytedance.android.livesdk.widget;

import X.C1424020n3F;
import X.C1424030n3G;
import X.C1424050n3I;
import X.C1435400nLb;
import X.InterfaceC1424040n3H;
import X.InterfaceC671050QDs;
import X.InterfaceC918970Zue;
import Y.ACListenerS257S0200000_30;
import Y.AConsumerS117S0100000_30;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.room.api.ssposter.util.QrCodeConfigHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveAnchorMusicEffectTaskManager;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class BroadcastKtvEffectMusicWidget extends RoomRecyclableWidget {
    public InterfaceC1424040n3H a;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        LiveAnchorMusicEffectTaskManager.Companion.LIZ();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1424050n3I.class).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1173), 565));
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1424030n3G.class).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1174), 565));
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1424020n3F.class).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1175), 565));
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLJJIJIIJIL(new InterfaceC671050QDs() { // from class: X.0n2i
            @Override // X.InterfaceC671050QDs
            public final void qg(C638600OuV msg, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
                C1423700n2j c1423700n2j;
                InterfaceC1162704Zy<C1423700n2j> interfaceC1162704ZyZn1;
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
                if (msg.LIZ == 40 && msg.LIZIZ == 102 && msg.LIZJ == 1000001 && msg.LIZLLL != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(msg.LIZLLL);
                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a.dataCenter, 0L, 2);
                        if (roomContextLIZLLL == null || (interfaceC1162704ZyZn1 = roomContextLIZLLL.Zn1()) == null || (c1423700n2j = interfaceC1162704ZyZn1.getValue()) == null) {
                            c1423700n2j = new C1423700n2j("", "", 4);
                        }
                        if (jSONObject.has("data")) {
                            String string = JSONObjectProtectorUtils.getString(jSONObject, "data");
                            if (QrCodeConfigHelper.LIZIZ(string)) {
                                JSONObject jSONObject2 = new JSONObject(string);
                                if (jSONObject2.has("apply_status") && JSONObjectProtectorUtils.getInt(jSONObject2, "apply_status") == 1) {
                                    C2359291HGy.LIZLLL().sendLog("livesdk_interact_effect_music_info_valid", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("song_id", c1423700n2j.LIZIZ), TuplesKt.to(Constants.APP_ID, c1423700n2j.LIZ)), new Object[0]);
                                    ToastUtil.centerToast("打开成功");
                                    return;
                                }
                            }
                        }
                        LiveDialog.Builder builder = new LiveDialog.Builder(this.a.getContext(), 4);
                        Boolean value = C1408410me4.LIZ.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        boolean zBooleanValue = value.booleanValue();
                        C297850BfA c297850BfA = builder.LIZ;
                        c297850BfA.LJIIJJI = zBooleanValue;
                        c297850BfA.LJIIJ = false;
                        c297850BfA.LIZLLL = "特效加载失败，点击确认重新加载";
                        builder.LIZJ(0, "确认", new ACListenerS257S0200000_30(this.a, c1423700n2j, 22));
                        builder.LJII();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.w.BroadcastKtvEffectMusicWidget$onLoad$4", "onReceiverMsg", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        });
    }
}
